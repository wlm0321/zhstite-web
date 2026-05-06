/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac56;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindJBPeopleDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonBathInsureEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class NewPeopleJBBS
/*     */   extends BSSupport
/*     */ {
/*     */   public Object save(FindJBPeopleDTO qemDTO) throws AppException {
/*  46 */     JSONArray jList = JSONArray.fromObject(qemDTO.getgrid1Data());
/*  47 */     for (int i = 0; i < jList.size(); i++) {
/*  48 */       JSONObject jObj = jList.getJSONObject(i);
/*  49 */       boolean checked = jObj.getBoolean("check");
/*  50 */       if (checked) {
/*  51 */         HBSession sess = HBUtil.getHBSession();
/*  52 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/*  53 */         String ac22_308 = "";
/*  54 */         List<Ac22> ac22_s = sess.createQuery("from Ac22 where aac001=" + aac001).list();
/*  55 */         for (int k = 0; k < ac22_s.size(); k++)
/*     */         {
/*  57 */           ac22_308 = ((Ac22)ac22_s.get(k)).getAaz308().toString();
/*     */         }
/*  59 */         List<Ac56> ac56List = sess.createQuery(
/*  60 */             "from Ac56 where aaz002=:aaz002 and aaz308=" + ac22_308).setLong("aaz002", 
/*  61 */             jObj.getLong("aaz002")).list();
/*     */         
/*  63 */         for (int j = 0; j < ac56List.size(); j++) {
/*  64 */           Ac56 ac56 = ac56List.get(j);
/*  65 */           ac56.setAae011(
/*  66 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  67 */           ac56.setAae036(HBUtil.getSysdate());
/*  68 */           ac56.setFlag("1");
/*     */           
/*  70 */           sess.update(ac56);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  75 */     return null;
/*     */   }
/*     */   
/*     */   public Object update(FindJBPeopleDTO qemDTO) throws AppException {
/*  79 */     JSONArray jList = JSONArray.fromObject(qemDTO.getgrid1Data());
/*  80 */     for (int i = 0; i < jList.size(); i++) {
/*  81 */       JSONObject jObj = jList.getJSONObject(i);
/*  82 */       boolean checked = jObj.getBoolean("check");
/*  83 */       HBSession sess = HBUtil.getHBSession();
/*  84 */       List<Ac56> ac56List = sess.createQuery(
/*  85 */           "from Ac56 where aaz002=:aaz002 ").setLong("aaz002", 
/*  86 */           jObj.getLong("aaz002")).list();
/*  87 */       if (checked) {
/*  88 */         for (int j = 0; j < ac56List.size(); j++) {
/*  89 */           Ac56 ac56 = ac56List.get(j);
/*  90 */           ac56.setAae011(
/*  91 */               SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  92 */           ac56.setAae036(HBUtil.getSysdate());
/*  93 */           ac56.setFlag("3");
/*     */           
/*  95 */           sess.update(ac56);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 100 */     return null;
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
/*     */   public List<FindJBPeopleDTO> queryJBMaster(FindJBPeopleDTO qemDTO) throws AppException {
/* 112 */     String sql = new String();
/* 113 */     HBSession sess = HBUtil.getHBSession();
/* 114 */     if (!qemDTO.getaae036_str().equals("")) {
/* 115 */       sql = String.valueOf(sql) + " and to_char(c.aae036,'yyyymmdd')>=" + 
/* 116 */         DateUtil.strDateToNum(qemDTO.getaae036_str()).toString();
/*     */     }
/* 118 */     if (!qemDTO.getaae036_end().equals("")) {
/* 119 */       sql = String.valueOf(sql) + " and to_char(c.aae036,'yyyymmdd')<=" + 
/* 120 */         DateUtil.strDateToNum(qemDTO.getaae036_end()).toString();
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 125 */     Long aaz002_s = Long.valueOf(0L);
/* 126 */     sql = "from Ac56 a,Operationaudit o,SbdsUserlog s,Ac22 c,Ac01 d where s.functionid='6fa274bfb85e7ce540b9b6eaa408526e' and eae024='0'  and a.aaz308=c.aaz308  and o.opseno=s.opseno  and c.aac001=d.aac001 and o.seno=a.aaz002 and o.seno=a.aaz002" + sql;
/* 127 */     if (qemDTO.getbiaoji().equals("true")) {
/* 128 */       sql = String.valueOf(sql) + " and a.flag='1'";
/*     */     } else {
/* 130 */       sql = String.valueOf(sql) + " and a.flag<>'2' and a.flag<>'3'";
/*     */     } 
/* 132 */     List<?> queryList = sess.createQuery(sql).list();
/* 133 */     if (queryList.isEmpty()) {
/* 134 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/* 136 */     List<FindJBPeopleDTO> dtolst = new ArrayList<FindJBPeopleDTO>();
/*     */     
/* 138 */     for (int i = 0; i < queryList.size(); i++) {
/* 139 */       FindJBPeopleDTO emDTO = new FindJBPeopleDTO();
/* 140 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], emDTO);
/* 141 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], emDTO);
/* 142 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], emDTO);
/* 143 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[3], emDTO);
/* 144 */       CopyIgnoreProperty.copy(((Object[])queryList.get(i))[4], emDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 150 */       dtolst.add(emDTO);
/*     */     } 
/*     */     
/* 153 */     return dtolst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Aa10> findAa10(String aaa103, String aaa100) throws AppException {
/* 160 */     HBSession sess = HBUtil.getHBSession();
/* 161 */     List<Aa10> list = sess.createQuery(" from Aa10 where aaa103='" + aaa103 + "' and aaa100='" + aaa100 + "'").list();
/* 162 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(FindJBPeopleDTO qemDTO) throws AppException {
/* 169 */     Long aaz002_s = Long.valueOf(0L);
/* 170 */     JSONArray jList = JSONArray.fromObject(qemDTO.getgrid1Data());
/* 171 */     HBSession session = HBUtil.getHBSession();
/* 172 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 173 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 174 */     PersonBathInsureEventBS eventbs = new PersonBathInsureEventBS();
/* 175 */     for (int i = 0; i < jList.size(); i++) {
/* 176 */       JSONObject jObj = jList.getJSONObject(i);
/* 177 */       boolean checked = jObj.getBoolean("check");
/* 178 */       Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 179 */       if (checked) {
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
/* 190 */         List<Ac17> ac17_s = session.createQuery("from Ac17 where aac001=" + aac001).list();
/* 191 */         List<Ac21> ac21_s = session.createQuery("from Ac21 where aac001=" + aac001).list();
/* 192 */         List<Ac22> ac22_s = session.createQuery("from Ac22 where aac001=" + aac001).list();
/* 193 */         List<Ac30> ac30_s = session.createQuery("from Ac30 where aac001=" + aac001).list();
/* 194 */         String sqll = "";
/* 195 */         String ac22_308 = "";
/* 196 */         if (ac17_s.size() > 0)
/* 197 */           for (int m = 0; m < ac17_s.size(); m++)
/* 198 */             sqll = String.valueOf(sqll) + ((Ac17)ac17_s.get(m)).getAaz308().toString() + ",";  
/*     */         int k;
/* 200 */         for (k = 0; k < ac21_s.size(); k++) {
/* 201 */           sqll = String.valueOf(sqll) + ((Ac21)ac21_s.get(k)).getAaz308().toString() + ",";
/*     */         }
/* 203 */         for (k = 0; k < ac22_s.size(); k++) {
/* 204 */           sqll = String.valueOf(sqll) + ((Ac22)ac22_s.get(k)).getAaz308().toString() + ",";
/* 205 */           ac22_308 = String.valueOf(ac22_308) + ((Ac22)ac22_s.get(k)).getAaz308().toString() + ",";
/*     */         } 
/* 207 */         for (k = 0; k < ac30_s.size(); k++) {
/* 208 */           sqll = String.valueOf(sqll) + ((Ac30)ac30_s.get(k)).getAaz308().toString() + ", 0";
/*     */         }
/* 210 */         Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 and a.aaz308 in (" + sqll + ")");
/* 211 */         query.setLong("aaz002", jObj.getLong("aaz002"));
/*     */ 
/*     */         
/* 214 */         List<Aa50> listAa50 = query.list();
/* 215 */         List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 216 */         List<Ac20> list_ac20 = new ArrayList<Ac20>();
/*     */         
/* 218 */         if (listAa50.size() <= 0)
/* 219 */           throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?"); 
/*     */         int j;
/* 221 */         for (j = 0; j < listAa50.size(); j++) {
/* 222 */           Aa50 aa50 = listAa50.get(j);
/*     */           
/* 224 */           if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 225 */             Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 226 */             Ac02DTO ac02 = new Ac02DTO();
/* 227 */             CopyEventBeanExtends.copy(ac21, ac02);
/* 228 */             ac02.setEaz132("1");
/* 229 */             ac02.setEac070("0");
/* 230 */             ac02.setAac008("1");
/* 231 */             ac02.setAae031(ac21.getAae030());
/* 232 */             list_ac02.add(ac02);
/*     */           }
/* 234 */           else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 235 */             Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 236 */             Ac20DTO ac20 = new Ac20DTO();
/* 237 */             CopyEventBeanExtends.copy(ac22, ac20);
/* 238 */             ac20.setAae031(ac22.getAae030());
/* 239 */             ac20.setEaz132("1");
/* 240 */             ac20.setAac031("1");
/* 241 */             list_ac20.add(ac20);
/*     */           } 
/*     */         } 
/*     */         
/* 245 */         bs.insuredRelationMaintain(list_ac02, ((Ac20)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 246 */         bs.entrustRelationMaintain(list_ac20, ((Ac20)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/*     */ 
/*     */         
/* 249 */         if (((Ac20)list_ac20.get(0)).getAae140().equalsIgnoreCase("12") || ((Ac20)list_ac20.get(0)).getAae140().equalsIgnoreCase("17")) {
/* 250 */           ac22_308 = ac22_308.substring(0, ac22_308.length() - 1);
/* 251 */           Query query1 = session.createQuery(" from Ac56 a where a.aaz002 =:aaz002 and a.aaz308 in (" + ac22_308 + ")");
/* 252 */           query1.setLong("aaz002", jObj.getLong("aaz002"));
/* 253 */           List<Ac56> listAc56 = query1.list();
/* 254 */           for (int l = 0; l < listAc56.size(); l++) {
/* 255 */             Ac56 ac56 = listAc56.get(l);
/* 256 */             ac56.setFlag("2");
/* 257 */             session.update(ac56);
/*     */           } 
/*     */         } 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 264 */         for (j = 0; j < listAa50.size(); j++) {
/* 265 */           Aa50 aa50 = listAa50.get(j);
/* 266 */           if ("AC30".equalsIgnoreCase(aa50.getAaz309())) {
/* 267 */             sxbs.load(aa50.getAaz308());
/* 268 */             sxbs.audit2();
/*     */           } 
/*     */         } 
/* 271 */         session.flush();
/*     */         
/* 273 */         BusinessLogBS.auditBusLog(Long.valueOf(jObj.getLong("aaz002")), "1", "1");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\NewPeopleJBBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
