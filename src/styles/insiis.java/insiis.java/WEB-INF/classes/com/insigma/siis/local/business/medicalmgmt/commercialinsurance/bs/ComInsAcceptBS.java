/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.commercialinsurance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.MedicalSearchBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.commercialinsurance.entity.Kd13;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kc55;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsuranceaccept.BankInfoDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsuranceaccept.ComInsAcceptDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class ComInsAcceptBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<ComInsAcceptDTO> queryAcceptInfo(ComInsAcceptDTO cradto) throws AppException {
/*  33 */     HBSession sess = HBUtil.getHBSession();
/*  34 */     StringBuffer sql = new StringBuffer();
/*  35 */     sql
/*  36 */       .append(" select y.ekc001,y.aae127,y.aae030,y.aae031,y.aac003,y.aae135,y.aaa170,y.aae128,y.aae129, y.ake007,y.aae019,y.ake024,y.aae145,k.aae008,k.eaz049,y.eaz050,k.aae009,k.aae010,y.eke009,y.eke010, (case when (select count(1) from kd14 aaa where aaa.ekc001 in (select aa.ekc001 from kd14 aa  where aa.ekc001 = y.ekc001))>0 then '宸蹭娇鐢? when (select count(1) from kd24 aaa  where aaa.ekc001 in (select aa.ekc001 from kd24 aa where aa.ekc001 = y.ekc001))>0 then '宸蹭娇鐢? else '鏈娇鐢? end) sfysy  from kd13 y left join Kc54 k on (k.aae145 in ('11','51') and k.aae100='1'  and y.aac001=k.aac001 and y.eke100=k.eke100)  where y.aae100='1' ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  44 */     if (!cradto.getAac001().equals("") && cradto.getAac001() != null && 
/*  45 */       cradto.getAac001().longValue() != 0L) {
/*  46 */       sql.append(" and y.aac001= " + cradto.getAac001());
/*     */     }
/*  48 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  49 */     List<ComInsAcceptDTO> queryList = sQLQuery.list();
/*  50 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BankInfoDTO getBankInfo(Long aac001, String eaz050) throws AppException {
/*  56 */     BankInfoDTO dto = new BankInfoDTO();
/*  57 */     HBSession sess = HBUtil.getHBSession();
/*  58 */     String sql = new String();
/*  59 */     sql = String.valueOf(sql) + 
/*  60 */       " select aaa.eke100,aaa.aae145,aaa.eaz050,aaa.aae008,aaa.eaz049,aaa.aae009,aaa.aae010 from " + 
/*  61 */       " (select a.eke100,a.aae145,nvl(a.eaz050,'2') eaz050,a.aae008,a.eaz049,case when (a.aae009 is null or a.aae009 = '') then " + 
/*  62 */       " (select aa.aac003 from ac01 aa where aa.aac001=a.aac001) else a.aae009 end aae009,a.aae010  from kc54 a " + 
/*  63 */       " where a.aae145 in ('11','51') and a.aae100='1' and a.aac001=" + 
/*  64 */       aac001 + ") aaa  ";
/*  65 */     if (eaz050 != null && !eaz050.equals("3")) {
/*  66 */       sql = String.valueOf(sql) + " where aaa.eaz050='" + eaz050 + "' ";
/*     */     }
/*  68 */     sql = String.valueOf(sql) + " order by aaa.eaz050";
/*  69 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/*  70 */     if (sQLQuery.list().size() > 0) {
/*  71 */       Object[] obj = sQLQuery.list().get(0);
/*  72 */       dto.setEke100(Long.valueOf(Long.parseLong(obj[0].toString())));
/*  73 */       dto.setAae145((String)obj[1]);
/*  74 */       dto.setEaz050((String)obj[2]);
/*  75 */       dto.setAae008((String)obj[3]);
/*  76 */       dto.setEaz049((String)obj[4]);
/*  77 */       dto.setAae009((String)obj[5]);
/*  78 */       dto.setAae010((String)obj[6]);
/*  79 */       (new MedicalSearchBS()).checkBankCount(aac001, dto.getEaz050());
/*     */     } 
/*  81 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(ComInsAcceptDTO dto) throws Exception {
/*  92 */     HBSession sess = HBUtil.getHBSession();
/*  93 */     Kd13 kd13 = new Kd13();
/*  94 */     CopyEventBeanExtends.copy(dto, kd13);
/*  95 */     Long ekc001 = kd13.getEkc001();
/*     */     
/*  97 */     if (ekc001 != null && ekc001.longValue() != 0L) {
/*  98 */       Kd13 kd13pd = (Kd13)sess.get(Kd13.class, Long.valueOf(Math.abs(ekc001.longValue())));
/*  99 */       List<?> list = sess.createQuery(
/* 100 */           "from Kd14 where aac001=" + kd13.getAac001() + 
/* 101 */           " and ekc001=" + kd13pd.getEkc001()).list();
/* 102 */       if (list.size() > 0) {
/* 103 */         throw new AppException("鍙楃悊鍗曞凡琚娇鐢紝涓嶅厑璁歌皟鏁存垨鍒犻櫎锛?);
/*     */       }
/*     */     } 
/* 106 */     List<?> kd14List = sess.createQuery(
/* 107 */         "from Kd14 where aac001=" + kd13.getAac001() + 
/* 108 */         " and ake024='" + kd13.getAke024() + "'").list();
/* 109 */     if (kd14List.size() > 0) {
/* 110 */       throw new AppException("璇ヤ繚闄╁崟鍙峰凡琚瘯绠楋紝涓嶅厑璁搁噸鏂板彈鐞嗭紒");
/*     */     }
/* 112 */     List<?> kd24List = sess.createQuery(
/* 113 */         "from Kd24 a,Kd25 b where a.aaz227=b.aaz227 and b.aka077='0' and a.aac001=" + kd13.getAac001() + 
/* 114 */         " and a.ake024='" + kd13.getAke024() + "'").list();
/* 115 */     if (kd24List.size() > 0) {
/* 116 */       throw new AppException("璇ヤ繚闄╁崟鍙峰凡琚粨绠楋紝涓嶅厑璁搁噸鏂板彈鐞嗭紒");
/*     */     }
/* 118 */     if (ekc001.longValue() == 0L) {
/* 119 */       ekc001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKC001")));
/* 120 */       String sql = "From Kc51 Where Aac001 = " + 
/* 121 */         kd13.getAac001() + 
/* 122 */         " And Aae030 <= " + 
/* 123 */         DateUtil.sysDateToNum().toString() + 
/* 124 */         " And " + 
/* 125 */         DateUtil.sysDateToNum().toString() + 
/* 126 */         " <= nvl(Aae031, '99999999') and aae100 = 1 order by aae140";
/* 127 */       Query queryKc51 = sess.createQuery(sql);
/* 128 */       List<Kc51> kc51List = queryKc51.list();
/* 129 */       if (kc51List.size() > 0) {
/* 130 */         kd13.setAae140(((Kc51)kc51List.get(0)).getAae140());
/* 131 */         kd13.setEae020(((Kc51)kc51List.get(0)).getEae020());
/*     */       } else {
/* 133 */         kd13.setAae140("");
/* 134 */         kd13.setEae020("");
/*     */       } 
/*     */       
/* 137 */       String aae001 = DateUtil.sysDateToNum().toString().substring(0, 4);
/*     */       
/* 139 */       if (!aae001.equals(ekc001.toString().substring(0, 4))) {
/* 140 */         throw new AppException("鍙楃悊缂栧彿鍓?浣嶄笉绛変簬鏈勾搴︼紝璇烽€氱煡绠＄悊鍛樺鍙楃悊缂栧彿杩涜鍒濆鍖?);
/*     */       }
/* 142 */       kd13.setEkc001(ekc001);
/* 143 */       kd13.setAae127(DateUtil.sysDateToNum());
/* 144 */       kd13.setAae100("1");
/* 145 */       kd13.setAae011(
/* 146 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 147 */       kd13.setAae036(HBUtil.getSysdate());
/* 148 */       kd13.setAae016("1");
/* 149 */       kd13.setEke009(dto.getEke009());
/* 150 */       kd13.setEke010(dto.getEke010());
/* 151 */       kd13.setAae014(
/* 152 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 153 */       kd13.setAae015(HBUtil.getSysdate());
/* 154 */       if (repeat(dto)) {
/* 155 */         sess.save(kd13);
/*     */       } else {
/* 157 */         throw new AppException("璇ュ彂绁ㄥ凡缁忓彈鐞嗘垨缁撶畻杩囷紝涓嶈兘鍐嶆鍙楃悊");
/*     */       }
/*     */     
/* 160 */     } else if (ekc001.longValue() > 0L) {
/* 161 */       if (dto.getAae031() != null && dto.getAae030() != null && 
/* 162 */         dto.getAae031().longValue() < dto.getAae030().longValue()) {
/* 163 */         throw new AppException("澶辨晥鏃堕棿涓嶈兘灏忎簬鐢熸晥鏃堕棿 璇蜂笟鍔＄‘璁?);
/*     */       }
/* 165 */       kd13 = (Kd13)sess.get(Kd13.class, ekc001);
/* 166 */       kd13.setAae030(dto.getAae030());
/* 167 */       kd13.setAae031(dto.getAae031());
/* 168 */       kd13.setAae128(dto.getAae128());
/* 169 */       kd13.setAae129(dto.getAae129());
/* 170 */       kd13.setAke007(dto.getAke007());
/* 171 */       kd13.setAae019(dto.getAae019());
/* 172 */       kd13.setAke024(dto.getAke024());
/* 173 */       kd13.setEke009(dto.getEke009());
/* 174 */       kd13.setEke010(dto.getEke010());
/* 175 */       kd13.setAae127(DateUtil.sysDateToNum());
/* 176 */       kd13.setAae011(
/* 177 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 178 */       kd13.setAae036(HBUtil.getSysdate());
/* 179 */       kd13.setAae016("1");
/* 180 */       kd13.setAae014(
/* 181 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 182 */       kd13.setAae015(HBUtil.getSysdate());
/* 183 */       if (repeatUpeat(dto)) {
/* 184 */         sess.update(kd13);
/*     */       } else {
/* 186 */         throw new AppException("璇ュ彂绁ㄥ凡缁忓彈鐞嗘垨缁撶畻杩囷紝涓嶈兘鍐嶆鍙楃悊");
/*     */       } 
/*     */     } else {
/*     */       
/* 190 */       ekc001 = Long.valueOf(ekc001.longValue() * -1L);
/* 191 */       kd13 = (Kd13)sess.get(Kd13.class, ekc001);
/* 192 */       kd13.setAae100("0");
/* 193 */       kd13.setEke009(dto.getEke009());
/* 194 */       kd13.setEke010(dto.getEke010());
/* 195 */       kd13.setAae014(
/* 196 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 197 */       kd13.setAae015(HBUtil.getSysdate());
/* 198 */       if (repeatUpeat(dto)) {
/* 199 */         sess.update(kd13);
/*     */       } else {
/* 201 */         throw new AppException("璇ュ彂绁ㄥ凡缁忓彈鐞嗘垨缁撶畻杩囷紝涓嶈兘鍐嶆鍙楃悊");
/*     */       } 
/*     */     } 
/* 204 */     return ekc001;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveKc55(ComInsAcceptDTO dto) throws AppException {
/* 212 */     HBSession sess = HBUtil.getHBSession();
/* 213 */     Query query = sess.createQuery("from Kc55 where aac001=:aac001");
/* 214 */     query.setLong("aac001", dto.getAac001().longValue());
/* 215 */     List<Kc55> listKc55 = query.list();
/* 216 */     if (listKc55.size() > 0) {
/* 217 */       if (dto.getEac101() != null && !"".equals(dto.getEac101())) {
/* 218 */         if (((Kc55)listKc55.get(0)).getEac101() == null || 
/* 219 */           "".equals(((Kc55)listKc55.get(0)).getEac101())) {
/* 220 */           ((Kc55)listKc55.get(0)).setEac101(dto.getEac101());
/* 221 */         } else if (!((Kc55)listKc55.get(0)).getEac101().equals(dto.getEac101())) {
/* 222 */           ((Kc55)listKc55.get(0)).setEac101(dto.getEac101());
/*     */         } 
/*     */       }
/* 225 */       if (dto.getAae0142() != null && !"".equals(dto.getAae0142())) {
/* 226 */         if (((Kc55)listKc55.get(0)).getAae014() == null || 
/* 227 */           "".equals(((Kc55)listKc55.get(0)).getAae014())) {
/* 228 */           ((Kc55)listKc55.get(0)).setAae014(dto.getAae0142());
/*     */         }
/* 230 */         else if (!((Kc55)listKc55.get(0)).getAae014().equals(dto.getAae0142())) {
/* 231 */           ((Kc55)listKc55.get(0)).setAae014(dto.getAae0142());
/*     */         } 
/*     */       }
/* 234 */       sess.update(listKc55.get(0));
/*     */     } else {
/* 236 */       Kc55 kc55 = new Kc55();
/* 237 */       kc55.setEkz041(Long.valueOf(HBUtil.getSequence("SQ_EKZ041")));
/* 238 */       if (dto.getEac101() != null && !"".equals(dto.getEac101())) {
/* 239 */         kc55.setEac101(dto.getEac101());
/*     */       }
/* 241 */       if (dto.getAae0142() != null && !"".equals(dto.getAae0142())) {
/* 242 */         kc55.setAae014(dto.getAae0142());
/*     */       }
/* 244 */       if ((dto.getEac101() != null && !"".equals(dto.getEac101())) || (
/* 245 */         dto.getAae0142() != null && 
/* 246 */         !"".equals(dto.getAae0142()))) {
/* 247 */         kc55.setAac001(dto.getAac001());
/* 248 */         sess.save(kc55);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public boolean repeat(ComInsAcceptDTO dto) throws AppException {
/* 254 */     HBSession sess = HBUtil.getHBSession();
/* 255 */     Long aac001 = dto.getAac001();
/* 256 */     String eke009 = dto.getEke009();
/* 257 */     String eke010 = dto.getEke010();
/* 258 */     String sql13 = "from Kd13 k where k.aac001=" + aac001 + " and k.eke009= '" + eke009 + "' and k.eke010= '" + eke010 + "'";
/* 259 */     String sql14 = "from Kd14 k where k.aac001=" + aac001 + " and k.eke009= '" + eke009 + "' and k.eke010= '" + eke010 + "'";
/* 260 */     String sql24 = "from Kd24 k where k.aac001=" + aac001 + " and k.eke009= '" + eke009 + "' and k.eke010= '" + eke010 + "'";
/* 261 */     Query querykd13 = sess.createQuery(sql13);
/* 262 */     Query querykd14 = sess.createQuery(sql14);
/* 263 */     Query querykd24 = sess.createQuery(sql24);
/* 264 */     List<?> querykd13List = querykd13.list();
/* 265 */     List<?> querykd14List = querykd14.list();
/* 266 */     List<?> querykd24List = querykd24.list();
/*     */     
/* 268 */     if (querykd13List.size() > 0 || querykd14List.size() > 0 || querykd24List.size() > 0) {
/* 269 */       return false;
/*     */     }
/*     */     
/* 272 */     return true;
/*     */   }
/*     */   
/*     */   public boolean repeatUpeat(ComInsAcceptDTO dto) throws AppException {
/* 276 */     HBSession sess = HBUtil.getHBSession();
/* 277 */     Long ekc001 = dto.getEkc001();
/* 278 */     Long aac001 = dto.getAac001();
/* 279 */     String eke009 = dto.getEke009();
/* 280 */     String eke010 = dto.getEke010();
/* 281 */     String sql13 = "from Kd13 k where k.aac001=" + aac001 + " and k.eke009= '" + eke009 + "' and k.eke010= '" + eke010 + "' and k.ekc001 = '" + ekc001 + "'";
/* 282 */     String sql14 = "from Kd14 k where k.aac001=" + aac001 + " and k.eke009= '" + eke009 + "' and k.eke010= '" + eke010 + "'";
/* 283 */     String sql24 = "from Kd24 k where k.aac001=" + aac001 + " and k.eke009= '" + eke009 + "' and k.eke010= '" + eke010 + "'";
/* 284 */     Query querykd13 = sess.createQuery(sql13);
/* 285 */     Query querykd14 = sess.createQuery(sql14);
/* 286 */     Query querykd24 = sess.createQuery(sql24);
/* 287 */     List<?> querykd13List = querykd13.list();
/* 288 */     List<?> querykd14List = querykd14.list();
/* 289 */     List<?> querykd24List = querykd24.list();
/*     */     
/* 291 */     if (querykd13List.size() > 0 || querykd14List.size() > 0 || querykd24List.size() > 0) {
/* 292 */       return false;
/*     */     }
/*     */     
/* 295 */     return true;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\commercialinsurance\bs\ComInsAcceptBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
