/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.singleterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ac01DataDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchCutInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac13;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac14;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SingleterminateBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Object save(BatchCutInsureDTO dto) throws AppException {
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  43 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  44 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  45 */     eventDto.setAaz002(dto.getAaz002());
/*  46 */     List<String> aae140List = new ArrayList<String>();
/*  47 */     UnitsPublicBS upbs = new UnitsPublicBS();
/*  48 */     SysCal syscal = new SysCal();
/*  49 */     for (int i = 0; i < dto.getAb02List().size(); i++) {
/*  50 */       String aae140 = ((Ab02DataDTO)dto.getAb02List().get(i)).getAae140();
/*  51 */       aae140List.add(aae140);
/*     */     } 
/*     */     
/*  54 */     for (int j = 0; j < dto.getAc01List().size(); j++) {
/*  55 */       Long aac001 = ((Ac01DataDTO)dto.getAc01List().get(j)).getAac001();
/*  56 */       List<Ac20> ac20list = bs.findPersonInsureInfo(aac001, aae140List, Long.valueOf(dto.getAaz001()), "'1','2'");
/*  57 */       if (ac20list != null && !ac20list.isEmpty()) {
/*  58 */         for (int k = 0; k < ac20list.size(); k++) {
/*  59 */           eventDto.setAaz309("AC05");
/*  60 */           Long aaz308 = null;
/*     */           try {
/*  62 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  63 */           } catch (Exception e) {
/*  64 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*  66 */           Ac05 ac05 = new Ac05();
/*  67 */           ac05.setAaz308(aaz308);
/*  68 */           ac05.setAac050(dto.getAac050());
/*  69 */           ac05.setAaz159(((Ac20)ac20list.get(k)).getAaz159());
/*  70 */           ac05.setAaz157(((Ac20)ac20list.get(k)).getAaz157());
/*  71 */           if (((Ac20)ac20list.get(k)).getAae140().equalsIgnoreCase("10") || ((Ac20)ac20list.get(k)).getAae140().equalsIgnoreCase("11")) {
/*  72 */             ac05.setAae035(Long.valueOf(((Ac01DataDTO)dto.getAc01List().get(j)).getAae035()));
/*     */           } else {
/*  74 */             ac05.setAae035(syscal.getOpym());
/*     */           } 
/*     */           
/*  77 */           ac05.setAae160(dto.getAae160());
/*  78 */           ac05.setAae036(HBUtil.getSysdate());
/*  79 */           ac05.setAae011(name);
/*  80 */           sess.save(ac05);
/*     */           
/*  82 */           Ac24 ac24 = new Ac24();
/*  83 */           ac24.setAaz308(aaz308);
/*  84 */           ac24.setEae001("AC20");
/*  85 */           ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/*  86 */           ac24.setAae122("AAC031");
/*  87 */           ac24.setAae123(((Ac20)ac20list.get(k)).getAac031());
/*  88 */           ac24.setAae124("3");
/*  89 */           ac24.setAae121("涓汉缂磋垂鐘舵€?);
/*  90 */           sess.save(ac24);
/*     */ 
/*     */           
/*  93 */           if (bs.getEab014(Long.valueOf(dto.getAaz001())).equalsIgnoreCase("0") && 
/*  94 */             Long.valueOf(((Ac01DataDTO)dto.getAc01List().get(j)).getAae035()).longValue() < syscal.getOpym().longValue() && ((
/*  95 */             (Ac20)ac20list.get(k)).getAae140().equals("10") || ((Ac20)ac20list.get(k)).getAae140().equals("11"))) {
/*  96 */             List<Ac43> ac43Lst = upbs.checkac43two(((Ac20)ac20list.get(k)).getAac001(), Long.valueOf(((Ac01DataDTO)dto.getAc01List().get(j)).getAae035()), syscal.getOpym(), ((Ac20)ac20list.get(k)).getAae140(), Long.valueOf(dto.getAaz001()));
/*  97 */             if (ac43Lst != null && !ac43Lst.isEmpty()) {
/*     */               
/*  99 */               PropertyAlterDTO propertydto = bs.getPersonInfotoo(((Ac20)ac20list.get(k)).getAac001(), Long.valueOf(dto.getAaz001()));
/*     */               
/* 101 */               eventDto.setAaz309("AC13");
/* 102 */               Long aaz308_ac13 = BusinessLogBS.initializeBusEvent(eventDto);
/* 103 */               Ac13 ac13 = new Ac13();
/* 104 */               ac13.setAab033(dto.getAab033());
/* 105 */               ac13.setAaz308(aaz308_ac13);
/* 106 */               if (dto.getAab033().equals("2") || dto.getAab033().equals("6") || dto.getAab033().equals("7")) {
/* 107 */                 dto.setEaa035("1");
/*     */               } else {
/* 109 */                 dto.setEaa035("2");
/*     */               } 
/* 111 */               ac13.setEaa035(dto.getEaa035());
/* 112 */               ac13.setEaz040("浜哄憳鍑忓皯浜х敓閫€璐癸紒");
/* 113 */               if (propertydto.getEab014().equals("0")) {
/* 114 */                 ac13.setEaz133("1");
/*     */               } else {
/* 116 */                 ac13.setEaz133("2");
/*     */               } 
/* 118 */               sess.save(ac13);
/* 119 */               for (int m = 0; m < ac43Lst.size(); m++) {
/* 120 */                 Ac14 ac14 = new Ac14();
/* 121 */                 ac14.setAaz223(((Ac43)ac43Lst.get(m)).getAaz223());
/* 122 */                 ac14.setAaz308(ac13.getAaz308());
/* 123 */                 ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/* 124 */                 sess.save(ac14);
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 141 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\singleterminate\SingleterminateBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
