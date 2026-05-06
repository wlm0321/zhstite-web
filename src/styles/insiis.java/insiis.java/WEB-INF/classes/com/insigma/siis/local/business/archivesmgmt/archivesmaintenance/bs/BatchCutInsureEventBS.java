/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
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
/*     */ 
/*     */ public class BatchCutInsureEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Object save(BatchCutInsureDTO dto) throws AppException {
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  42 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  43 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  44 */     eventDto.setAaz002(dto.getAaz002());
/*  45 */     Long aaz001 = Long.valueOf(dto.getAaz001());
/*     */     
/*  47 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*  48 */     UnitsPublicBS upbs = new UnitsPublicBS();
/*  49 */     SysCal syscal = new SysCal();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     for (int j = 0; j < dto.getAc01List().size(); j++) {
/*  56 */       Long aac001 = ((Ac01DataDTO)dto.getAc01List().get(j)).getAac001();
/*  57 */       List<Ac20> ac20list = bs.findPersonInsureInfotwo(aac001, Long.valueOf(dto.getAaz001()), "'1','2'");
/*  58 */       if (ac20list != null && !ac20list.isEmpty()) {
/*  59 */         for (int i = 0; i < ac20list.size(); i++) {
/*  60 */           eventDto.setAaz309("AC05");
/*  61 */           Long aaz308 = null;
/*     */           try {
/*  63 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  64 */           } catch (Exception e) {
/*  65 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*  67 */           Ac05 ac05 = new Ac05();
/*  68 */           ac05.setAaz308(aaz308);
/*  69 */           ac05.setAac050(dto.getAac050());
/*  70 */           ac05.setAaz159(((Ac20)ac20list.get(i)).getAaz159());
/*  71 */           ac05.setAaz157(((Ac20)ac20list.get(i)).getAaz157());
/*  72 */           if (((Ac20)ac20list.get(i)).getAae140().equalsIgnoreCase("10") || ((Ac20)ac20list.get(i)).getAae140().equalsIgnoreCase("11")) {
/*  73 */             ac05.setAae035(Long.valueOf(((Ac01DataDTO)dto.getAc01List().get(j)).getAae035()));
/*     */           } else {
/*  75 */             ac05.setAae035(syscal.getOpym());
/*     */           } 
/*     */ 
/*     */           
/*  79 */           ac05.setAae160(((Ac01DataDTO)dto.getAc01List().get(j)).getAae160());
/*  80 */           ac05.setAae036(HBUtil.getSysdate());
/*  81 */           ac05.setAae011(name);
/*  82 */           sess.save(ac05);
/*     */           
/*  84 */           Ac24 ac24 = new Ac24();
/*  85 */           ac24.setAaz308(aaz308);
/*  86 */           ac24.setEae001("AC20");
/*  87 */           ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/*  88 */           ac24.setAae122("AAC031");
/*  89 */           ac24.setAae123(((Ac20)ac20list.get(i)).getAac031());
/*  90 */           ac24.setAae124("3");
/*  91 */           ac24.setAae121("涓汉缂磋垂鐘舵€?);
/*  92 */           sess.save(ac24);
/*     */ 
/*     */           
/*  95 */           if (ppbs.getEab014(Long.valueOf(dto.getAaz001())).equalsIgnoreCase("0") && 
/*  96 */             Long.valueOf(((Ac01DataDTO)dto.getAc01List().get(j)).getAae035()).longValue() < syscal.getOpym().longValue() && ((
/*  97 */             (Ac20)ac20list.get(i)).getAae140().equals("10") || ((Ac20)ac20list.get(i)).getAae140().equals("11"))) {
/*  98 */             List<Ac43> ac43Lst = upbs.checkac43two(((Ac20)ac20list.get(i)).getAac001(), Long.valueOf(((Ac01DataDTO)dto.getAc01List().get(j)).getAae035()), syscal.getOpym(), ((Ac20)ac20list.get(i)).getAae140(), aaz001);
/*  99 */             if (ac43Lst != null && !ac43Lst.isEmpty()) {
/*     */               
/* 101 */               PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(((Ac20)ac20list.get(i)).getAac001(), Long.valueOf(dto.getAaz001()));
/*     */               
/* 103 */               eventDto.setAaz309("AC13");
/* 104 */               Long aaz308_ac13 = BusinessLogBS.initializeBusEvent(eventDto);
/* 105 */               Ac13 ac13 = new Ac13();
/* 106 */               ac13.setAab033(dto.getAab033());
/* 107 */               ac13.setAaz308(aaz308_ac13);
/* 108 */               if (dto.getAab033().equals("2") || dto.getAab033().equals("6") || dto.getAab033().equals("7")) {
/* 109 */                 dto.setEaa035("1");
/*     */               } else {
/* 111 */                 dto.setEaa035("2");
/*     */               } 
/* 113 */               ac13.setEaa035(dto.getEaa035());
/* 114 */               ac13.setEaz040("浜哄憳鍑忓皯浜х敓閫€璐癸紒");
/* 115 */               if (propertydto.getEab014().equals("0")) {
/* 116 */                 ac13.setEaz133("1");
/*     */               } else {
/* 118 */                 ac13.setEaz133("2");
/*     */               } 
/* 120 */               sess.save(ac13);
/* 121 */               for (int k = 0; k < ac43Lst.size(); k++) {
/* 122 */                 Ac14 ac14 = new Ac14();
/* 123 */                 ac14.setAaz223(((Ac43)ac43Lst.get(k)).getAaz223());
/* 124 */                 ac14.setAaz308(ac13.getAaz308());
/* 125 */                 ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/* 126 */                 sess.save(ac14);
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
/*     */     
/* 144 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\BatchCutInsureEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
