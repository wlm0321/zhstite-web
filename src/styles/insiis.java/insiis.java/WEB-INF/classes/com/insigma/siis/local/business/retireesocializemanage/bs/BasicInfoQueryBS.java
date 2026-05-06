/*     */ package WEB.com.insigma.siis.local.business.retireesocializemanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.injury.bs.ArchivesAlterBS;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If02;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If04;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.basicinfoquery.BasicInfoDto;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.basicinfoquery.BasicinfoQueryDto;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.basicinfoquery.If02InfoDto;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BasicInfoQueryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public BasicInfoDto getIc10(Long aac001) throws AppException {
/*  35 */     BasicInfoDto dto = new BasicInfoDto();
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     Query queryIc10 = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','11','13','16') and t.id.aae140 not in (select b.eae003 from Acd7 b where b.aac001=:aac001 and b.eae003='10' and b.eac059='1003' and b.eac060='100305')");
/*     */     
/*  39 */     queryIc10.setLong("aac001", aac001.longValue());
/*  40 */     if (queryIc10.list().size() == 1)
/*  41 */     { CopyIgnoreProperty.copy(queryIc10.list().get(0), dto); }
/*  42 */     else { if (queryIc10.list().size() > 1 && queryIc10.list().size() < 0) {
/*  43 */         throw new AppException("鑾峰彇璇ヤ汉鍛樼殑淇℃伅鍑洪敊");
/*     */       }
/*  45 */       throw new AppException("娌℃湁璇ヤ汉鍛樼殑閫€浼戜俊鎭?); }
/*     */ 
/*     */     
/*  48 */     Query queryAc60 = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11','13','16') and t.id.eae003 not in (select b.eae003 from Acd7 b where b.aac001=:aac001 and b.eae003='10' and b.eac059='1003' and b.eac060='100305')");
/*  49 */     queryAc60.setLong("aac001", aac001.longValue());
/*  50 */     if (queryAc60.list().size() > 0) {
/*  51 */       CopyIgnoreProperty.copy(queryAc60.list().get(0), dto);
/*  52 */       dto.setEae003(((Ac60)queryAc60.list().get(0)).getId().getEae003());
/*  53 */       Ab01 ab01 = (Ab01)sess.load(Ab01.class, ((Ac60)queryAc60.list().get(0)).getAaz001());
/*  54 */       dto.setAab001(ab01.getAab001());
/*     */     } else {
/*  56 */       throw new AppException("鑾峰彇璇ヤ汉鍛樼殑寰呴亣鍙戞斁淇℃伅鍑洪敊");
/*     */     } 
/*  58 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac01 checkPerson(Long aac001) throws AppException {
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*  66 */     Query queryAc01 = sess.createQuery("from Ac01 where aac001=:aac001");
/*  67 */     queryAc01.setLong("aac001", aac001.longValue());
/*  68 */     List<Ac01> ac01List = queryAc01.list();
/*  69 */     if (ac01List.size() > 0) {
/*  70 */       return ac01List.get(0);
/*     */     }
/*  72 */     throw new AppException("鑾峰彇浜哄憳鍩烘湰淇℃伅鍑洪敊");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveIf02(BasicinfoQueryDto dto) throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */     
/*  83 */     List<Long> listAac001_2 = new ArrayList<Long>();
/*  84 */     SysCal syscal = new SysCal();
/*  85 */     Long aaz308 = null;
/*  86 */     for (int i = 0; i < dto.getLists().size(); i++) {
/*  87 */       if ("1".equals(((If02InfoDto)dto.getLists().get(i)).getSign())) {
/*     */         
/*  89 */         If02 if02 = new If02();
/*  90 */         CopyIgnoreProperty.copy(dto.getLists().get(i), if02);
/*  91 */         if02.setAae036(HBUtil.getSysdate());
/*     */         
/*  93 */         aaz308 = null;
/*     */         try {
/*  95 */           aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF02");
/*  96 */         } catch (Exception exception) {}
/*     */ 
/*     */         
/*  99 */         if02.setAaz308(aaz308);
/* 100 */         sess.save(if02);
/*     */       } 
/*     */       
/* 103 */       if ("2".equals(((If02InfoDto)dto.getLists().get(i)).getSign())) {
/* 104 */         Query queryIf02 = sess.createQuery("from If02 where aac001=:aac001 and aac001_2=:aac001_2");
/* 105 */         queryIf02.setLong("aac001", dto.getAac001().longValue());
/* 106 */         queryIf02.setLong("aac001_2", ((If02InfoDto)dto.getLists().get(i)).getAac001_2().longValue());
/* 107 */         List<If02> if02List = queryIf02.list();
/* 108 */         If02 if02 = new If02();
/* 109 */         if (if02List.size() > 0) {
/* 110 */           if02 = if02List.get(0);
/*     */         }
/*     */ 
/*     */         
/* 114 */         If02 if02new = new If02();
/* 115 */         CopyIgnoreProperty.copy(dto.getLists().get(i), if02new);
/* 116 */         List<ArchivesAlterDetailDTO> list = null;
/*     */         
/* 118 */         aaz308 = null;
/*     */         try {
/* 120 */           aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF02");
/* 121 */         } catch (Exception exception) {}
/*     */ 
/*     */         
/* 124 */         if02new.setAaz308(aaz308);
/* 125 */         list = ArchivesAlterBS.propertyCompare(if02, if02new, "IF02");
/* 126 */         for (int j = 0; j < list.size(); j++) {
/* 127 */           If04 if04 = new If04();
/* 128 */           aaz308 = null;
/*     */           try {
/* 130 */             aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF04");
/* 131 */           } catch (Exception exception) {}
/*     */ 
/*     */           
/* 134 */           if04.setAaz308(aaz308);
/* 135 */           if04.setAac001(dto.getAac001());
/* 136 */           if04.setAac001_2(((If02InfoDto)dto.getLists().get(i)).getAac001_2());
/* 137 */           if04.setAae002(syscal.getOpym());
/* 138 */           if04.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 139 */           if04.setAae036(HBUtil.getSysdate());
/*     */           
/* 141 */           if04.setEae001(((ArchivesAlterDetailDTO)list.get(j)).getEae001());
/* 142 */           if04.setAae122(((ArchivesAlterDetailDTO)list.get(j)).getEae015());
/* 143 */           if04.setAae123(((ArchivesAlterDetailDTO)list.get(j)).getEae017());
/* 144 */           if04.setAae124(((ArchivesAlterDetailDTO)list.get(j)).getEae018());
/* 145 */           if04.setAae121(((ArchivesAlterDetailDTO)list.get(j)).getEae016());
/* 146 */           sess.save(if04);
/*     */         } 
/* 148 */         sess.delete(if02);
/* 149 */         sess.save(if02new);
/*     */       } 
/*     */       
/* 152 */       listAac001_2.add(((If02InfoDto)dto.getLists().get(i)).getAac001_2());
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 157 */     Query queryIf02_2 = sess.createQuery("from If02 where aac001=:aac001 ");
/* 158 */     queryIf02_2.setLong("aac001", dto.getAac001().longValue());
/* 159 */     List<If02> if02List_2 = queryIf02_2.list();
/* 160 */     if (if02List_2.size() > 0)
/* 161 */       for (int k = 0; k < if02List_2.size(); k++) {
/* 162 */         boolean boo = listAac001_2.contains(((If02)if02List_2.get(k)).getAac001_2());
/* 163 */         if (!boo)
/* 164 */           sess.delete(if02List_2.get(k)); 
/*     */       }  
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\retireesocializemanage\bs\BasicInfoQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
