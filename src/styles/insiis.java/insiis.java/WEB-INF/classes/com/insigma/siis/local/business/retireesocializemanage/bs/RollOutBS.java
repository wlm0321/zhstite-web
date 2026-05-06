/*     */ package WEB.com.insigma.siis.local.business.retireesocializemanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd3;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd4;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd4Id;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If01;
/*     */ import com.insigma.siis.local.business.retireesocializemanage.entity.If06;
/*     */ import com.insigma.siis.local.module.retireesocializemanage.rollout.RollOutDto;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class RollOutBS
/*     */   extends BSSupport
/*     */ {
/*     */   public String getEab009ByAac001(Long aac001) throws AppException {
/*  24 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  26 */     Query queryIf01_2 = sess.createQuery("from If01 where aac001=:aac001 ");
/*  27 */     queryIf01_2.setLong("aac001", aac001.longValue());
/*  28 */     List<If01> if01List_2 = queryIf01_2.list();
/*  29 */     if (if01List_2.size() != 1) {
/*     */       
/*  31 */       if (if01List_2.size() > 1)
/*     */       {
/*  33 */         return "鑾峰彇璇ヤ汉鍛樼ぞ浼氬寲绠＄悊淇℃伅鏈夎锛?;
/*     */       }
/*     */       
/*  36 */       return "娌℃湁璇ヤ汉鍛樼ぞ浼氬寲绠＄悊淇℃伅锛?;
/*     */     } 
/*     */     
/*  39 */     Query queryIf01 = sess.createQuery("from If01 where aac001=:aac001 and (ifa051 is null or ifa051<>'1') ");
/*  40 */     queryIf01.setLong("aac001", aac001.longValue());
/*  41 */     List<If01> if01List = queryIf01.list();
/*  42 */     if (if01List.size() == 1) {
/*  43 */       return ((If01)if01List.get(0)).getEab009();
/*     */     }
/*     */     
/*  46 */     return "璇ヤ汉鍛樺凡杞嚭浣嗚繕鏈浆鍏ワ紝璇峰埌杞叆妯″潡杩涜鎿嶄綔";
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(RollOutDto dto) throws AppException {
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*  52 */     SysCal syscal = new SysCal();
/*     */     
/*  54 */     Query queryIf01 = sess.createQuery("from If01 where aac001=:aac001 and (ifa051 is null or ifa051!='1') ");
/*  55 */     queryIf01.setLong("aac001", dto.getAac001().longValue());
/*  56 */     List<If01> if01List = queryIf01.list();
/*  57 */     if (if01List.size() == 1) {
/*  58 */       ((If01)if01List.get(0)).setIfa051("1");
/*  59 */       sess.update(if01List.get(0));
/*     */       
/*  61 */       Long aaz308 = null;
/*     */       try {
/*  63 */         aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF06");
/*  64 */       } catch (Exception exception) {}
/*     */ 
/*     */       
/*  67 */       If06 if06 = new If06();
/*  68 */       if06.setAaz308(aaz308);
/*  69 */       if06.setAac001(dto.getAac001());
/*  70 */       if06.setEab009(dto.getEab009());
/*  71 */       if06.setEab030(((If01)if01List.get(0)).getEab030());
/*  72 */       if06.setEab009_2(dto.getEab0092());
/*  73 */       if06.setEab030_2("");
/*  74 */       if06.setAae036(HBUtil.getSysdate());
/*  75 */       if06.setIfa050("0");
/*  76 */       sess.save(if06);
/*     */     } else {
/*     */       
/*  79 */       Query queryIf01_2 = sess.createQuery("from If01 where aac001=:aac001 and ifa051='1' ");
/*  80 */       queryIf01_2.setLong("aac001", dto.getAac001().longValue());
/*  81 */       List<If01> if01List_2 = queryIf01_2.list();
/*  82 */       if (if01List_2.size() == 1) {
/*  83 */         throw new AppException("璇ヤ汉鍛樺凡杞嚭浣嗚繕鏈浆鍏ワ紝璇峰埌杞叆妯″潡杩涜鎿嶄綔");
/*     */       }
/*  85 */       throw new AppException("璇ヤ汉鍛樻病鏈夌ぞ浼氬寲绠＄悊淇℃伅锛?);
/*     */     } 
/*     */ 
/*     */     
/*  89 */     if ("99".equals(dto.getEab0092())) {
/*  90 */       Query queryAc60 = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('10','11','13','16') ");
/*  91 */       queryAc60.setLong("aac001", dto.getAac001().longValue());
/*  92 */       List<Ac60> ac60List = queryAc60.list();
/*  93 */       if (ac60List.size() == 1) {
/*  94 */         Ac60 ac60 = new Ac60();
/*  95 */         ac60 = ac60List.get(0);
/*     */         
/*  97 */         Acd3 acd3 = new Acd3();
/*  98 */         Long aaz308 = null;
/*     */         try {
/* 100 */           aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACD3");
/* 101 */         } catch (Exception exception) {}
/*     */ 
/*     */         
/* 104 */         acd3.setAaz308(aaz308);
/*     */         
/* 106 */         acd3.setAaz002(dto.getAaz002());
/* 107 */         acd3.setAae002(syscal.getOpym());
/* 108 */         acd3.setAac001(ac60.getId().getAac001());
/* 109 */         acd3.setAaz159(ac60.getAaz159());
/* 110 */         acd3.setEic021("");
/* 111 */         sess.save(acd3);
/*     */         
/* 113 */         Acd4 acd4 = new Acd4();
/* 114 */         Acd4Id id = new Acd4Id();
/* 115 */         aaz308 = null;
/*     */         try {
/* 117 */           aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACD4");
/* 118 */         } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */         
/* 122 */         id.setAaz308(aaz308);
/* 123 */         id.setEae001("AC60");
/* 124 */         id.setEae015("EAB009");
/* 125 */         acd4.setEae016("闀囪閬?);
/* 126 */         acd4.setEae017(ac60.getEab009());
/* 127 */         acd4.setEae018(dto.getEab0092());
/* 128 */         acd4.setId(id);
/* 129 */         sess.save(acd4);
/*     */         
/* 131 */         if (dto.getAae005() != null && !"".equals(dto.getAae005())) {
/* 132 */           acd4 = new Acd4();
/* 133 */           id = new Acd4Id();
/* 134 */           aaz308 = null;
/*     */           try {
/* 136 */             aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACD4");
/* 137 */           } catch (Exception exception) {}
/*     */ 
/*     */           
/* 140 */           id.setAaz308(aaz308);
/* 141 */           id.setEae001("AC60");
/* 142 */           id.setEae015("AAE005");
/* 143 */           acd4.setEae016("鑱旂郴鐢佃瘽");
/* 144 */           acd4.setEae017(ac60.getAae005());
/* 145 */           acd4.setEae018(dto.getAae005());
/* 146 */           acd4.setId(id);
/* 147 */           sess.save(acd4);
/*     */         } 
/*     */         
/* 150 */         if (dto.getAae006() != null && !"".equals(dto.getAae006())) {
/* 151 */           acd4 = new Acd4();
/* 152 */           id = new Acd4Id();
/* 153 */           aaz308 = null;
/*     */           try {
/* 155 */             aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACD4");
/* 156 */           } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */           
/* 160 */           id.setAaz308(aaz308);
/* 161 */           id.setEae001("AC60");
/* 162 */           id.setEae015("AAE006");
/* 163 */           acd4.setEae016("瀹跺涵鍦板潃");
/* 164 */           acd4.setEae017(ac60.getAae006());
/* 165 */           acd4.setEae018(dto.getAae006());
/* 166 */           acd4.setId(id);
/* 167 */           sess.save(acd4);
/*     */         } 
/*     */         
/* 170 */         if (dto.getAae007() != null && !"".equals(dto.getAae007())) {
/* 171 */           acd4 = new Acd4();
/* 172 */           id = new Acd4Id();
/* 173 */           aaz308 = null;
/*     */           try {
/* 175 */             aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "ACD4");
/* 176 */           } catch (Exception exception) {}
/*     */ 
/*     */ 
/*     */           
/* 180 */           id.setAaz308(aaz308);
/* 181 */           id.setEae001("AC60");
/* 182 */           id.setEae015("AAE007");
/* 183 */           acd4.setEae016("閭斂缂栫爜");
/* 184 */           acd4.setEae017(ac60.getAae007());
/* 185 */           acd4.setEae018(dto.getAae007());
/* 186 */           acd4.setId(id);
/* 187 */           sess.save(acd4);
/*     */         } 
/*     */         
/* 190 */         ac60.setEab009(dto.getEab0092());
/* 191 */         if (dto.getAae005() != null && !"".equals(dto.getAae005())) {
/* 192 */           ac60.setAae005(dto.getAae005());
/*     */         }
/* 194 */         if (dto.getAae006() != null && !"".equals(dto.getAae006())) {
/* 195 */           ac60.setAae006(dto.getAae006());
/*     */         }
/* 197 */         if (dto.getAae007() != null && !"".equals(dto.getAae007())) {
/* 198 */           ac60.setAae007(dto.getAae007());
/*     */         }
/*     */         
/* 201 */         sess.update(ac60);
/*     */       } else {
/*     */         
/* 204 */         throw new AppException("鑾峰彇浜哄憳鐨勫畾鏈熷緟閬囧彂鏀炬。妗堟湁璇?);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\retireesocializemanage\bs\RollOutBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
