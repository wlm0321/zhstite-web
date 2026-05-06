/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.projectisregistered;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae52;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae53;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrganizationPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab08;
/*     */ import com.insigma.siis.local.module.oldagemgmt.projectisregistered.ProjectIsRegisteredDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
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
/*     */ public class ProjectIsRegisteredBS
/*     */ {
/*     */   public String produceAab001() throws AppException {
/*  61 */     String aab001 = null;
/*  62 */     String aab001_seq = null;
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     CommonQueryBS query = new CommonQueryBS();
/*  65 */     query.setConnection(sess.connection());
/*  66 */     String sql = "select last_number from user_sequences where sequence_name='SQ_AUTOAAB001_2'";
/*     */     
/*  68 */     for (int i = 0;; i++) {
/*     */ 
/*     */       
/*     */       try {
/*  72 */         query.setQuerySQL(sql);
/*  73 */         Vector<?> vector = query.query();
/*  74 */         Iterator<?> iterator = vector.iterator();
/*  75 */         if (iterator != null)
/*     */         {
/*  77 */           while (iterator.hasNext()) {
/*     */             
/*  79 */             HashMap tmp = (HashMap)iterator.next();
/*  80 */             aab001 = tmp.get("last_number").toString();
/*     */           } 
/*     */         }
/*  83 */       } catch (Exception e) {
/*  84 */         throw new AppException("鐢熸垚鍗曚綅缂栧彿鍑洪敊!", e);
/*     */       } 
/*  86 */       if (checkProAab001(aab001) != null) {
/*     */         break;
/*     */       }
/*  89 */       aab001_seq = HBUtil.getSequence("SQ_AUTOAAB001_2");
/*     */     } 
/*     */ 
/*     */     
/*  93 */     return aab001;
/*     */   }
/*     */   
/*     */   public String checkProAab001(String aab001) throws AppException {
/*  97 */     OrganizationPublicBS bs = new OrganizationPublicBS();
/*     */     try {
/*  99 */       bs.getOrgInfo(aab001);
/* 100 */     } catch (Exception e) {
/*     */       try {
/* 102 */         checkAe53(aab001);
/* 103 */       } catch (Exception ex) {
/* 104 */         return aab001;
/*     */       } 
/*     */     } 
/* 107 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Ae53 checkAe53(String aab001) throws AppException {
/* 113 */     HBSession session = HBUtil.getHBSession();
/* 114 */     Query query = session.createQuery("from Ae53 a where a.aaz312 = 'aab001' and a.aaz313 ='" + aab001 + "'");
/* 115 */     if (query.list().size() <= 0) {
/* 116 */       throw new AppException("鍗曚綅缂栫爜涓嶅瓨鍦?);
/*     */     }
/* 118 */     Ae53 Ae53 = query.list().get(0);
/* 119 */     return Ae53;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ProjectIsRegisteredDTO dto) throws AppException {
/* 125 */     HBSession sess = HBUtil.getHBSession();
/* 126 */     Date aae036 = new Date();
/* 127 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/* 128 */     String date = sdf.format(aae036);
/* 129 */     String date1 = String.valueOf(date.substring(0, 4)) + date.substring(5, 7) + date.substring(8, 10);
/* 130 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     
/* 132 */     Long aaz001 = dto.getAaz001();
/* 133 */     Long aaz308 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308")));
/* 134 */     Long aaz040 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ040")));
/* 135 */     Long aaz311 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ311")));
/* 136 */     Ab01 ab01 = new Ab01();
/* 137 */     ab01.setAaz001(aaz001);
/* 138 */     ab01.setAaz308(aaz308);
/* 139 */     ab01.setAab001(dto.getAab001().toString());
/* 140 */     ab01.setAab019("90");
/* 141 */     ab01.setAab020("900");
/* 142 */     ab01.setEab010("0");
/* 143 */     ab01.setEab014("0");
/* 144 */     ab01.setEab026("0");
/* 145 */     sess.save(ab01);
/*     */ 
/*     */ 
/*     */     
/* 149 */     Ab02 ab02 = new Ab02();
/* 150 */     ab02.setAaa027("499");
/* 151 */     ab02.setAab033(dto.getAab033());
/* 152 */     ab02.setAab050(Long.valueOf(Long.parseLong(date1)));
/* 153 */     ab02.setAab051("1");
/* 154 */     ab02.setAae011(aae011);
/* 155 */     ab02.setAae030(Long.valueOf(Long.parseLong(String.valueOf(dto.getEae285().substring(0, 4)) + dto.getEae285().substring(5, 7) + dto.getEae285().substring(8, 10))));
/* 156 */     ab02.setAae036(aae036);
/* 157 */     ab02.setAae140(dto.getAae140());
/* 158 */     ab02.setAaz001(aaz001);
/* 159 */     ab02.setAaz040(aaz040);
/* 160 */     ab02.setAaz289(Long.valueOf(3020L));
/* 161 */     ab02.setAaz308(aaz308);
/* 162 */     ab02.setEac086("0");
/* 163 */     ab02.setEaz132("1");
/*     */     
/* 165 */     sess.save(ab02);
/*     */ 
/*     */     
/* 168 */     Ae10 ae10 = new Ae10();
/* 169 */     ae10.setAaz001(aaz001);
/* 170 */     ae10.setAaz308(aaz308);
/* 171 */     ae10.setAab301(dto.getAab301());
/* 172 */     ae10.setAab004(dto.getAab004());
/* 173 */     ae10.setAae045(dto.getAae045());
/* 174 */     ae10.setAae046(dto.getAae046());
/* 175 */     sess.save(ae10);
/*     */ 
/*     */     
/* 178 */     Ab08 ab08 = new Ab08();
/* 179 */     ab08.setAab005(dto.getAab005());
/* 180 */     ab08.setAab007(dto.getAab007());
/* 181 */     ab08.setAab033(dto.getAab033());
/* 182 */     ab08.setAab034(dto.getAab034());
/* 183 */     ab08.setAae004(dto.getAae004());
/* 184 */     ab08.setAae005(dto.getAae005());
/* 185 */     ab08.setAae006(dto.getAae006());
/* 186 */     ab08.setAae007(Double.valueOf(dto.getAae007().doubleValue() * 10000.0D));
/* 187 */     ab08.setAae008(dto.getAae008());
/* 188 */     ab08.setAae009(dto.getAae009());
/* 189 */     ab08.setAae010(dto.getAae010());
/* 190 */     ab08.setAae011(dto.getAae011());
/* 191 */     ab08.setAae058(dto.getAae058());
/* 192 */     ab08.setAaz001(aaz001);
/* 193 */     ab08.setEae278(Long.valueOf(Long.parseLong(String.valueOf(dto.getEae278().substring(0, 4)) + dto.getEae278().substring(5, 7) + dto.getEae278().substring(8, 10))));
/* 194 */     ab08.setEae285(Long.valueOf(Long.parseLong(String.valueOf(dto.getEae285().substring(0, 4)) + dto.getEae285().substring(5, 7) + dto.getEae285().substring(8, 10))));
/* 195 */     ab08.setEae286(dto.getEae286());
/*     */     
/* 197 */     ab08.setEae287(Long.valueOf(Long.parseLong(String.valueOf(dto.getEae287().substring(0, 4)) + dto.getEae287().substring(5, 7) + dto.getEae287().substring(8, 10))));
/* 198 */     ab08.setEaz049(dto.getEaz049());
/* 199 */     sess.save(ab08);
/*     */ 
/*     */ 
/*     */     
/* 203 */     Ae52 ae52 = new Ae52();
/* 204 */     ae52.setAaz308(aaz308);
/* 205 */     ae52.setAae009(dto.getAae009());
/* 206 */     ae52.setAaz311(aaz311);
/* 207 */     ae52.setAaz001(aaz001);
/* 208 */     ae52.setAae008(dto.getAae008());
/* 209 */     ae52.setAae010(dto.getAae010());
/* 210 */     ae52.setAaa082("230");
/* 211 */     sess.save(ae52);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\projectisregistered\ProjectIsRegisteredBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
