/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.SingleTableParameterMaintainBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceSubjectDTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad02;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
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
/*     */ public class FinanceSubjectBS
/*     */   extends SingleTableParameterMaintainBS<Ad02>
/*     */ {
/*     */   public FinanceSubjectDTO load(Long ead003) throws AppException {
/*  36 */     HBSession session = HBUtil.getHBSession();
/*  37 */     CommonQueryBS query = new CommonQueryBS();
/*  38 */     query.setConnection(session.connection());
/*  39 */     String sql = null;
/*  40 */     if (ead003 != null) {
/*  41 */       sql = "Select a.ead003,a.ead005,a.ead004,a.ead006,a.ead007,a.ead008,a.ead009,a.ead010,a.ead011,a.aaa157,SBP_PUBLIC.f_Get_Codeview('AAA157',a.aaa157) aaa157_s ,a.aaa121,SBP_PUBLIC.f_Get_Codeview('AAA121',a.aaa121) aaa121_s ,a.aab019, SBP_PUBLIC.f_Get_Codeview('AAB019',a.aab019) aab019_s,a.aab020,SBP_PUBLIC.f_Get_Codeview('AAB020',a.aab020) aab020_s ,a.eab009,SBP_PUBLIC.f_Get_Codeview('EAB009',a.eab009) eab009_s ,a.aaz107,case when (a.aaz107 is not null or a.aaz107 ='') then (select b.aae044 from kb01 b where b.aaz107 = a.aaz107) else '' end as aae044,  a.ead012,a.ead013,a.aae100,a.ead166,a.ead149 From Ad02 a where a.ead003=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*  49 */         ead003;
/*     */     } else {
/*  51 */       throw new AppException("涓嶅瓨鍦ㄥ緱璐㈠姟鍙栫敤鍙嬬鐩鍒欏弬鏁颁俊鎭?);
/*     */     } 
/*  53 */     FinanceSubjectDTO dto = null;
/*  54 */     query.setQuerySQL(sql);
/*  55 */     Vector<?> vector = query.query();
/*  56 */     Iterator<?> iterator = vector.iterator();
/*  57 */     if (iterator.hasNext()) {
/*  58 */       dto = new FinanceSubjectDTO();
/*  59 */       while (iterator.hasNext()) {
/*  60 */         HashMap tmp = (HashMap)iterator.next();
/*  61 */         if (tmp.get("ead003") != null)
/*  62 */           dto.setEad003(Long.valueOf(tmp.get("ead003").toString())); 
/*  63 */         if (tmp.get("ead005") != null)
/*  64 */           dto.setEad005(tmp.get("ead005").toString()); 
/*  65 */         if (tmp.get("ead004") != null)
/*  66 */           dto.setEad004(tmp.get("ead004").toString()); 
/*  67 */         if (tmp.get("ead006") != null)
/*  68 */           dto.setEad006(tmp.get("ead006").toString()); 
/*  69 */         if (tmp.get("ead007") != null)
/*  70 */           dto.setEad007(tmp.get("ead007").toString()); 
/*  71 */         if (tmp.get("ead008") != null)
/*  72 */           dto.setEad008(tmp.get("ead008").toString()); 
/*  73 */         if (tmp.get("ead009") != null)
/*  74 */           dto.setEad009(tmp.get("ead009").toString()); 
/*  75 */         if (tmp.get("ead010") != null)
/*  76 */           dto.setEad010(tmp.get("ead010").toString()); 
/*  77 */         if (tmp.get("ead011") != null)
/*  78 */           dto.setEad011(tmp.get("ead011").toString()); 
/*  79 */         if (tmp.get("aaa157") != null)
/*  80 */           dto.setAaa157(tmp.get("aaa157").toString()); 
/*  81 */         if (tmp.get("aaa157_s") != null)
/*  82 */           dto.setAaa157_s(tmp.get("aaa157_s").toString()); 
/*  83 */         if (tmp.get("aaa121") != null)
/*  84 */           dto.setAaa121(tmp.get("aaa121").toString()); 
/*  85 */         if (tmp.get("aaa121_s") != null)
/*  86 */           dto.setAaa121_s(tmp.get("aaa121_s").toString()); 
/*  87 */         if (tmp.get("aab019") != null)
/*  88 */           dto.setAab019(tmp.get("aab019").toString()); 
/*  89 */         if (tmp.get("aab019_s") != null)
/*  90 */           dto.setAab019_s(tmp.get("aab019_s").toString()); 
/*  91 */         if (tmp.get("aab020") != null)
/*  92 */           dto.setAab020(tmp.get("aab020").toString()); 
/*  93 */         if (tmp.get("aab020_s") != null)
/*  94 */           dto.setAab020_s(tmp.get("aab020_s").toString()); 
/*  95 */         if (tmp.get("eab009") != null)
/*  96 */           dto.setEab009(tmp.get("eab009").toString()); 
/*  97 */         if (tmp.get("eab009_s") != null)
/*  98 */           dto.setEab009_s(tmp.get("eab009_s").toString()); 
/*  99 */         if (tmp.get("aaz107") != null)
/* 100 */           dto.setAaz107(Long.valueOf(tmp.get("aaz107").toString())); 
/* 101 */         if (tmp.get("ead012") != null)
/* 102 */           dto.setEad012(tmp.get("ead012").toString()); 
/* 103 */         if (tmp.get("ead013") != null)
/* 104 */           dto.setEad013(tmp.get("ead013").toString()); 
/* 105 */         if (tmp.get("aae100") != null)
/* 106 */           dto.setAae100(tmp.get("aae100").toString()); 
/* 107 */         if (tmp.get("ead166") != null)
/* 108 */           dto.setEad166(tmp.get("ead166").toString()); 
/* 109 */         if (tmp.get("ead149") != null)
/* 110 */           dto.setEad149(tmp.get("ead149").toString()); 
/*     */       } 
/*     */     } else {
/* 113 */       throw new AppException("涓嶅瓨鍦ㄥ緱璐㈠姟鍙栫敤鍙嬬鐩鍒欏弬鏁颁俊鎭?);
/*     */     } 
/* 115 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<FinanceSubjectDTO> query(String ead005) throws AppException {
/* 126 */     HBSession session = HBUtil.getHBSession();
/* 127 */     CommonQueryBS query = new CommonQueryBS();
/* 128 */     query.setConnection(session.connection());
/* 129 */     String sql = null;
/* 130 */     if (ead005 != null && !ead005.equals("")) {
/* 131 */       ead005 = ead005.replaceAll("'", "'");
/* 132 */       sql = "Select a.ead003,a.ead005,a.ead004,a.ead006,a.ead007,a.ead008,a.ead009,a.ead010,a.ead011,a.aaa157,SBP_PUBLIC.f_Get_Codeview('AAA157',a.aaa157) aaa157_s ,a.aaa121,SBP_PUBLIC.f_Get_Codeview('AAA121',a.aaa121) aaa121_s ,a.aab019, SBP_PUBLIC.f_Get_Codeview('AAB019',a.aab019) aab019_s,a.aab020,SBP_PUBLIC.f_Get_Codeview('AAB020',a.aab020) aab020_s ,a.eab009,SBP_PUBLIC.f_Get_Codeview('EAB009',a.eab009) eab009_s ,a.aaz107,a.ead012,a.ead013,a.aae100,a.ead166,a.ead149 From Ad02 a where a.ead005='" + 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 138 */         ead005 + "' order by a.aaa157";
/*     */     } else {
/* 140 */       sql = "Select a.ead003,a.ead005,a.ead004,a.ead006,a.ead007,a.ead008,a.ead009,a.ead010,a.ead011,a.aaa157,SBP_PUBLIC.f_Get_Codeview('AAA157',a.aaa157) aaa157_s ,a.aaa121,SBP_PUBLIC.f_Get_Codeview('AAA121',a.aaa121) aaa121_s ,a.aab019, SBP_PUBLIC.f_Get_Codeview('AAB019',a.aab019) aab019_s,a.aab020,SBP_PUBLIC.f_Get_Codeview('AAB020',a.aab020) aab020_s ,a.eab009,SBP_PUBLIC.f_Get_Codeview('EAB009',a.eab009) eab009_s ,a.aaz107,a.ead012,a.ead013,a.aae100,a.ead166,a.ead149 From Ad02 a order by a.aaa157";
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 148 */     query.setQuerySQL(sql);
/* 149 */     Vector<?> vector = query.query();
/* 150 */     Iterator<?> iterator = vector.iterator();
/* 151 */     List<FinanceSubjectDTO> list = new LinkedList<FinanceSubjectDTO>();
/* 152 */     if (iterator.hasNext()) {
/* 153 */       while (iterator.hasNext()) {
/* 154 */         FinanceSubjectDTO dto = new FinanceSubjectDTO();
/* 155 */         HashMap tmp = (HashMap)iterator.next();
/* 156 */         if (tmp.get("ead003") != null)
/* 157 */           dto.setEad003(Long.valueOf(tmp.get("ead003").toString())); 
/* 158 */         if (tmp.get("ead005") != null)
/* 159 */           dto.setEad005(tmp.get("ead005").toString()); 
/* 160 */         if (tmp.get("ead004") != null)
/* 161 */           dto.setEad004(tmp.get("ead004").toString()); 
/* 162 */         if (tmp.get("ead006") != null)
/* 163 */           dto.setEad006(tmp.get("ead006").toString()); 
/* 164 */         if (tmp.get("ead007") != null)
/* 165 */           dto.setEad007(tmp.get("ead007").toString()); 
/* 166 */         if (tmp.get("ead008") != null)
/* 167 */           dto.setEad008(tmp.get("ead008").toString()); 
/* 168 */         if (tmp.get("ead009") != null)
/* 169 */           dto.setEad009(tmp.get("ead009").toString()); 
/* 170 */         if (tmp.get("ead010") != null)
/* 171 */           dto.setEad010(tmp.get("ead010").toString()); 
/* 172 */         if (tmp.get("ead011") != null)
/* 173 */           dto.setEad011(tmp.get("ead011").toString()); 
/* 174 */         if (tmp.get("aaa157") != null)
/* 175 */           dto.setAaa157(tmp.get("aaa157").toString()); 
/* 176 */         if (tmp.get("aaa157_s") != null)
/* 177 */           dto.setAaa157_s(tmp.get("aaa157_s").toString()); 
/* 178 */         if (tmp.get("aaa121") != null)
/* 179 */           dto.setAaa121(tmp.get("aaa121").toString()); 
/* 180 */         if (tmp.get("aaa121_s") != null)
/* 181 */           dto.setAaa121_s(tmp.get("aaa121_s").toString()); 
/* 182 */         if (tmp.get("aab019") != null)
/* 183 */           dto.setAab019(tmp.get("aab019").toString()); 
/* 184 */         if (tmp.get("aab019_s") != null)
/* 185 */           dto.setAab019_s(tmp.get("aab019_s").toString()); 
/* 186 */         if (tmp.get("aab020") != null)
/* 187 */           dto.setAab020(tmp.get("aab020").toString()); 
/* 188 */         if (tmp.get("aab020_s") != null)
/* 189 */           dto.setAab020_s(tmp.get("aab020_s").toString()); 
/* 190 */         if (tmp.get("eab009") != null)
/* 191 */           dto.setEab009(tmp.get("eab009").toString()); 
/* 192 */         if (tmp.get("eab009_s") != null)
/* 193 */           dto.setEab009_s(tmp.get("eab009_s").toString()); 
/* 194 */         if (tmp.get("aaz107") != null)
/* 195 */           dto.setAaz107(Long.valueOf(tmp.get("aaz107").toString())); 
/* 196 */         if (tmp.get("ead012") != null)
/* 197 */           dto.setEad012(tmp.get("ead012").toString()); 
/* 198 */         if (tmp.get("ead013") != null)
/* 199 */           dto.setEad013(tmp.get("ead013").toString()); 
/* 200 */         if (tmp.get("aae100") != null)
/* 201 */           dto.setAae100(tmp.get("aae100").toString()); 
/* 202 */         if (tmp.get("ead166") != null)
/* 203 */           dto.setEad166(tmp.get("ead166").toString()); 
/* 204 */         if (tmp.get("ead149") != null)
/* 205 */           dto.setEad149(tmp.get("ead149").toString()); 
/* 206 */         list.add(dto);
/*     */       } 
/*     */     }
/* 209 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean gemination(FinanceSubjectDTO dto) throws AppException {
/* 219 */     HBSession session = HBUtil.getHBSession();
/* 220 */     Query query = session.createQuery("select count(a.ead003) from Ad02 a where a.ead005 =:ead005 and a.ead004 =:ead004 and a.aae100 =:aae100 and a.aaa157=:aaa157");
/*     */     
/* 222 */     query.setString("ead005", dto.getEad005());
/* 223 */     query.setString("ead004", dto.getEad004());
/* 224 */     query.setString("aae100", dto.getAae100());
/* 225 */     query.setString("aaa157", dto.getAaa157().trim());
/* 226 */     if (((Long)query.uniqueResult()).longValue() > 0L) {
/* 227 */       return true;
/*     */     }
/* 229 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\FinanceSubjectBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
