/*     */ package WEB.com.insigma.siis.local.business.retireesocializemanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If01;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If02;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.newadd.If02InfoDto;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.newadd.NewAddDto;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NewAddBS
/*     */   extends BSSupport
/*     */ {
/*     */   public boolean checkAae135(String aae135) {
/*  25 */     HBSession sess = HBUtil.getHBSession();
/*  26 */     Query queryAc01 = sess.createQuery("from Ac01 where aae135=:aae135");
/*  27 */     queryAc01.setString("aae135", aae135);
/*  28 */     if (queryAc01.list().size() > 0) {
/*  29 */       return true;
/*     */     }
/*  31 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAae135AndAac003(String aae135, String aac003) {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     Query queryAc01 = sess.createQuery("from Ac01 where aae135=:aae135 and aac003=:aac003");
/*  40 */     queryAc01.setString("aae135", aae135);
/*  41 */     queryAc01.setString("aac003", aac003);
/*  42 */     if (queryAc01.list().size() > 0) {
/*  43 */       return true;
/*     */     }
/*  45 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAa10(String aaa100, String aaa102) {
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     Query queryAa10 = sess.createQuery("from Aa10 where aaa100=:aaa100 and aaa102=:aaa102");
/*  54 */     queryAa10.setString("aaa100", aaa100);
/*  55 */     queryAa10.setString("aaa102", aaa102);
/*  56 */     if (queryAa10.list().size() > 0) {
/*  57 */       return true;
/*     */     }
/*  59 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAa10_2(String aaa100, String aaa102, String aaa105) {
/*  68 */     HBSession sess = HBUtil.getHBSession();
/*  69 */     Query queryAa10 = sess.createQuery("from Aa10 where aaa100=:aaa100 and aaa102=:aaa102 and aaa105=:aaa105");
/*  70 */     queryAa10.setString("aaa100", aaa100);
/*  71 */     queryAa10.setString("aaa102", aaa102);
/*  72 */     queryAa10.setString("aaa105", aaa105);
/*  73 */     if (queryAa10.list().size() > 0) {
/*  74 */       return true;
/*     */     }
/*  76 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkRetire(Long aac001) throws AppException {
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     Query queryIc10 = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','11','13','16') and t.id.aae140 not in (select b.eae003 from Acd7 b where b.aac001=:aac001 and b.eae003='10' and b.eac059='1003' and b.eac060='100305')");
/*     */     
/*  91 */     queryIc10.setLong("aac001", aac001.longValue());
/*  92 */     if (queryIc10.list().size() == 1)
/*  93 */       return true; 
/*  94 */     if (queryIc10.list().size() > 1 && queryIc10.list().size() < 0) {
/*  95 */       return false;
/*     */     }
/*  97 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAc60(Long aac001) throws AppException {
/* 108 */     HBSession sess = HBUtil.getHBSession();
/* 109 */     Query queryAc60 = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11','13','16') and t.id.eae003 not in (select b.eae003 from Acd7 b where b.aac001=:aac001 and b.eae003='10' and b.eac059='1003' and b.eac060='100305')");
/* 110 */     queryAc60.setLong("aac001", aac001.longValue());
/* 111 */     if (queryAc60.list().size() > 0) {
/* 112 */       return true;
/*     */     }
/* 114 */     return false;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAac001ByAae135(String aae135) throws AppException {
/* 124 */     HBSession sess = HBUtil.getHBSession();
/* 125 */     Query queryAc01 = sess.createQuery("from Ac01 where aae135=:aae135");
/* 126 */     queryAc01.setString("aae135", aae135);
/* 127 */     if (queryAc01.list().size() > 0) {
/* 128 */       return ((Ac01)queryAc01.list().get(0)).getAac001();
/*     */     }
/* 130 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkAac001InIf01(Long aac001) throws AppException {
/* 140 */     HBSession sess = HBUtil.getHBSession();
/* 141 */     Query queryIf01 = sess.createQuery("from If01 where aac001=:aac001");
/* 142 */     queryIf01.setLong("aac001", aac001.longValue());
/* 143 */     if (queryIf01.list().size() > 0) {
/* 144 */       return true;
/*     */     }
/* 146 */     return false;
/*     */   }
/*     */   
/*     */   public void save(NewAddDto dto) throws AppException {
/* 150 */     HBSession sess = HBUtil.getHBSession();
/* 151 */     Long aaz308 = null;
/*     */     try {
/* 153 */       aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF01");
/* 154 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/* 157 */     if (dto.getType2() != null && !"".equals(dto.getType2()) && "1".equals(dto.getType2()) && 
/* 158 */       dto.getLists().size() > 0)
/*     */     {
/* 160 */       for (int i = 0; i < dto.getLists().size(); i++) {
/* 161 */         If01 if01 = new If01();
/* 162 */         CopyIgnoreProperty.copy(dto.getLists().get(i), if01);
/* 163 */         SysCal syscal = new SysCal();
/* 164 */         if01.setAae036(HBUtil.getSysdate());
/* 165 */         if01.setAaz308(aaz308);
/* 166 */         if01.setAae002(syscal.getOpym());
/* 167 */         if01.setIfa009("0");
/* 168 */         if01.setEab009(dto.getEab0092());
/* 169 */         sess.save(if01);
/*     */       } 
/*     */     }
/*     */     
/* 173 */     if (dto.getType1() != null && !"".equals(dto.getType1()) && "1".equals(dto.getType1())) {
/*     */       
/* 175 */       If01 if01 = new If01();
/* 176 */       CopyIgnoreProperty.copy(dto, if01);
/* 177 */       SysCal syscal = new SysCal();
/* 178 */       if01.setAae036(HBUtil.getSysdate());
/* 179 */       if01.setAaz308(aaz308);
/* 180 */       if01.setAae002(syscal.getOpym());
/* 181 */       if01.setIfa009("0");
/* 182 */       sess.save(if01);
/*     */     } 
/*     */     
/* 185 */     if (dto.getType3() != null && !"".equals(dto.getType3()) && "1".equals(dto.getType3()) && 
/* 186 */       dto.getList2s().size() > 0)
/* 187 */       for (int i = 0; i < dto.getList2s().size(); i++) {
/* 188 */         Long aaz3082 = null;
/*     */         try {
/* 190 */           aaz3082 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF02");
/* 191 */         } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */         
/* 195 */         If02 if02 = new If02();
/* 196 */         CopyIgnoreProperty.copy(dto.getList2s().get(i), if02);
/* 197 */         if02.setAaz308(aaz3082);
/* 198 */         if02.setAac001(dto.getAac001());
/* 199 */         if02.setAae036(HBUtil.getSysdate());
/* 200 */         if02.setAac001_2(((If02InfoDto)dto.getList2s().get(i)).getAac0012());
/* 201 */         sess.save(if02);
/*     */       }  
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\retireesocializemanage\bs\NewAddBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
