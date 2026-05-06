/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.comm.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea32;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashSet;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.TreeMap;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InsuranceRelation2
/*     */   implements InsuranceRelationInterFace
/*     */ {
/*     */   public KeyAndValueDTO<List<Ac02DTO>, List<Ac20DTO>> Relation(InsuranceRelationDTO dto, String eac066) throws AppException {
/*  47 */     if (dto == null || ((dto.getAc02() == null || dto.getAc02().size() < 1) && (
/*  48 */       dto.getAc20() == null || dto.getAc20().size() < 1)))
/*  49 */       return null; 
/*  50 */     List<? super Ac02DTO> listac02 = dto.getAc02();
/*  51 */     List<? super Ac20DTO> listac20 = dto.getAc20();
/*     */     
/*  53 */     Ac01 ac01 = new Ac01();
/*     */     
/*  55 */     if (listac02 != null && listac02.size() > 0) {
/*  56 */       for (int i = 0; i < listac02.size(); i++) {
/*  57 */         Ac02 ac02 = new Ac02();
/*  58 */         Ac02 ac02_old = null;
/*  59 */         ac02 = (Ac02)listac02.get(i);
/*  60 */         ac01 = (Ac01)HBUtil.getHBSession().load(Ac01.class, ac02.getAac001());
/*  61 */         if (ac02_old != null && 
/*  62 */           !ac02.getAac008().equals(ac02_old.getAac008())) {
/*  63 */           throw new AppException("鍚屼竴鎵规锛屼釜浜哄弬淇濈姸鎬佸繀椤讳竴鑷达紒");
/*     */         }
/*  65 */         ac02_old = ac02;
/*     */       } 
/*     */     }
/*  68 */     if (listac20 != null && listac20.size() > 0) {
/*  69 */       for (int i = 0; i < listac20.size(); i++) {
/*  70 */         Ac20 ac20 = new Ac20();
/*  71 */         Ac20 ac20_old = null;
/*  72 */         ac20 = (Ac20)listac20.get(i);
/*  73 */         if (ac20_old != null && 
/*  74 */           !ac20.getAac031().equals(ac20_old.getAac031())) {
/*  75 */           throw new AppException("鍚屼竴鎵规锛屼釜浜虹即璐圭姸鎬佸繀椤讳竴鑷达紒");
/*     */         }
/*  77 */         ac20_old = ac20;
/*     */       } 
/*     */     }
/*  80 */     Map<Long, Set<String>> map = new TreeMap<Long, Set<String>>();
/*  81 */     List<Ac20DTO> list_ac20_old = getAc20(listac20);
/*  82 */     List<Ac02DTO> list_ac02_old = getHistoryRelation(map, listac02);
/*  83 */     KeyAndValueDTO<List<Ac02DTO>, List<Ac20DTO>> kandv_dto = new KeyAndValueDTO(list_ac02_old, list_ac20_old);
/*  84 */     if (listac02 != null && listac02.size() > 0 && 
/*  85 */       "1".equals(((Ac02)listac02.get(0)).getAac008()) && "1".equals(((Ac02)listac02.get(0)).getEaz132())) {
/*  86 */       getNowRelation(map, listac02);
/*  87 */       List<Ea32> list_ea32 = getEa32(eac066);
/*  88 */       if (list_ea32 == null || list_ea32.size() <= 0) {
/*  89 */         return kandv_dto;
/*     */       }
/*  91 */       if (ac01.getAaa029().equals("1")) {
/*  92 */         Relation(map, list_ea32);
/*     */       }
/*     */     } 
/*     */     
/*  96 */     return kandv_dto;
/*     */   }
/*     */ 
/*     */   
/*     */   private List<Ac20DTO> getAc20(List<? super Ac20DTO> list) throws AppException {
/* 101 */     HBSession session = HBUtil.getHBSession();
/* 102 */     List<Ac20DTO> list_ac20dto = null;
/* 103 */     double count = 2.0D;
/* 104 */     int begin = 0;
/* 105 */     int end = 2;
/* 106 */     if (list == null || list.size() < 1)
/* 107 */       return null; 
/* 108 */     List<Long> list_aac001 = new ArrayList<Long>();
/* 109 */     List<String> list_aae140 = new ArrayList<String>();
/* 110 */     for (int i = 0; i < list.size(); i++) {
/* 111 */       if (!list_aac001.contains(((Ac20)list.get(i)).getAac001()))
/* 112 */         list_aac001.add(((Ac20)list.get(i)).getAac001()); 
/* 113 */       if (!list_aae140.contains(((Ac20)list.get(i)).getAae140()))
/* 114 */         list_aae140.add(((Ac20)list.get(i)).getAae140()); 
/* 115 */       if ("11".equals(((Ac20)list.get(i)).getAae140()))
/* 116 */         list_aae140.add("10"); 
/* 117 */       if ("10".equals(((Ac20)list.get(i)).getAae140()))
/* 118 */         list_aae140.add("11"); 
/*     */     } 
/* 120 */     if (list_aac001.size() < 1 || list_aae140.size() < 1)
/* 121 */       return null; 
/* 122 */     List<Ac20> ac20_list = new ArrayList<Ac20>();
/* 123 */     String sql = "select * from Ac20 where aac001 in (:aac001) and aae140 in (:aae140) and aaz157 not in(select aaz157 from ac20 where  AAZ001 IN (select aaz001 from Ab01 where eab014='3') and aac031='3') ";
/*     */     
/* 125 */     SQLQuery sQLQuery = session.createSQLQuery(sql);
/* 126 */     int j = (int)Math.ceil(list_aac001.size() / 2.0D); int k;
/* 127 */     for (k = 0; k < j; k++) {
/* 128 */       if (k == j - 1) {
/* 129 */         sQLQuery.setParameterList("aac001", list_aac001.subList(begin, list_aac001.size()));
/*     */       } else {
/* 131 */         sQLQuery.setParameterList("aac001", list_aac001.subList(begin, end));
/* 132 */       }  sQLQuery.setParameterList("aae140", list_aae140);
/* 133 */       List<Object[]> li_ob = sQLQuery.list();
/* 134 */       List<Ac20> temp = new ArrayList<Ac20>();
/* 135 */       for (int m = 0; m < li_ob.size(); m++) {
/* 136 */         Ac20 ac20 = new Ac20();
/* 137 */         ac20.setAaz157(Long.valueOf(Long.parseLong(((Object[])li_ob.get(m))[0].toString())));
/* 138 */         ac20.setAaz159(Long.valueOf(Long.parseLong(((Object[])li_ob.get(m))[1].toString())));
/* 139 */         if (((Object[])li_ob.get(m))[2] != null)
/* 140 */           ac20.setAaz308(Long.valueOf(Long.parseLong(((Object[])li_ob.get(m))[2].toString()))); 
/* 141 */         if (((Object[])li_ob.get(m))[3] != null)
/* 142 */           ac20.setEaz132(((Object[])li_ob.get(m))[3].toString()); 
/* 143 */         if (((Object[])li_ob.get(m))[4] != null)
/* 144 */           ac20.setAaa027(((Object[])li_ob.get(m))[4].toString()); 
/* 145 */         if (((Object[])li_ob.get(m))[5] != null)
/* 146 */           ac20.setAaz001(Long.valueOf(Long.parseLong(((Object[])li_ob.get(m))[5].toString()))); 
/* 147 */         if (((Object[])li_ob.get(m))[6] != null)
/* 148 */           ac20.setAac001(Long.valueOf(Long.parseLong(((Object[])li_ob.get(m))[6].toString()))); 
/* 149 */         if (((Object[])li_ob.get(m))[7] != null)
/* 150 */           ac20.setAae140(((Object[])li_ob.get(m))[7].toString()); 
/* 151 */         if (((Object[])li_ob.get(m))[8] != null)
/* 152 */           ac20.setEac066(((Object[])li_ob.get(m))[8].toString()); 
/* 153 */         if (((Object[])li_ob.get(m))[9] != null)
/* 154 */           ac20.setAac013(((Object[])li_ob.get(m))[9].toString()); 
/* 155 */         if (((Object[])li_ob.get(m))[10] != null)
/* 156 */           ac20.setAaz289(Long.valueOf(Long.parseLong(((Object[])li_ob.get(m))[10].toString()))); 
/* 157 */         if (((Object[])li_ob.get(m))[11] != null)
/* 158 */           ac20.setAab033(((Object[])li_ob.get(m))[11].toString()); 
/* 159 */         if (((Object[])li_ob.get(m))[12] != null)
/* 160 */           ac20.setAae030(Long.valueOf(Long.parseLong(((Object[])li_ob.get(m))[12].toString()))); 
/* 161 */         if (((Object[])li_ob.get(m))[13] != null)
/* 162 */           ac20.setAic020(Double.valueOf(Double.parseDouble(((Object[])li_ob.get(m))[13].toString()))); 
/* 163 */         if (((Object[])li_ob.get(m))[14] != null)
/* 164 */           ac20.setAae300(((Object[])li_ob.get(m))[14].toString()); 
/* 165 */         if (((Object[])li_ob.get(m))[15] != null)
/* 166 */           ac20.setAac031(((Object[])li_ob.get(m))[15].toString()); 
/* 167 */         if (((Object[])li_ob.get(m))[16] != null)
/* 168 */           ac20.setAae011(((Object[])li_ob.get(m))[16].toString()); 
/* 169 */         if (((Object[])li_ob.get(m))[19] != null)
/* 170 */           ac20.setEzd001(((Object[])li_ob.get(m))[19].toString()); 
/* 171 */         if (((Object[])li_ob.get(m))[20] != null)
/* 172 */           ac20.setAae002(Long.valueOf(Long.parseLong(((Object[])li_ob.get(m))[20].toString()))); 
/* 173 */         temp.add(ac20);
/*     */       } 
/*     */       
/* 176 */       if (temp != null && temp.size() > 0)
/* 177 */         ac20_list.addAll(temp); 
/* 178 */       begin = (int)(begin + 2.0D);
/* 179 */       end = begin + 2;
/*     */     } 
/* 181 */     if (ac20_list == null || ac20_list.isEmpty())
/* 182 */       return null; 
/* 183 */     list_ac20dto = new ArrayList<Ac20DTO>();
/* 184 */     for (k = 0; k < ac20_list.size(); k++) {
/* 185 */       Ac20DTO ac20dto = new Ac20DTO();
/* 186 */       CopyIgnoreProperty.copy(ac20_list.get(k), ac20dto);
/* 187 */       list_ac20dto.add(ac20dto);
/*     */     } 
/* 189 */     ac20_list = null;
/* 190 */     return checkAc20(list, list_ac20dto);
/*     */   }
/*     */   private String getAae130(Long aac001) throws AppException {
/* 193 */     HBSession session = HBUtil.getHBSession();
/* 194 */     return ((Ac01)session.load(Ac01.class, aac001)).getAae135();
/*     */   }
/*     */   private List<Ac20DTO> checkAc20(List<? super Ac20DTO> list, List<Ac20DTO> list_ac20) throws AppException {
/* 197 */     if (list_ac20 == null || list_ac20.size() < 1)
/* 198 */       return null; 
/* 199 */     List<Ac20DTO> list_ac20_old = new ArrayList<Ac20DTO>();
/* 200 */     for (int i = 0; i < list.size(); i++) {
/* 201 */       Ac20DTO ac20 = list.get(i);
/* 202 */       String new_aac031 = ac20.getAac031();
/* 203 */       if ("2".equals(ac20.getAac031()))
/* 204 */         new_aac031 = "1"; 
/* 205 */       for (int j = 0; j < list_ac20.size(); j++) {
/* 206 */         String old_aac031 = ((Ac20DTO)list_ac20.get(j)).getAac031();
/* 207 */         if ("2".equals(((Ac20DTO)list_ac20.get(j)).getAac031()))
/* 208 */           old_aac031 = "1"; 
/* 209 */         if (!"30".equals(ac20.getAae140()) && 
/* 210 */           ac20.getAac001().longValue() == ((Ac20DTO)list_ac20.get(j)).getAac001().longValue() && 
/* 211 */           ac20.getAae140().equalsIgnoreCase(((Ac20DTO)list_ac20.get(j)).getAae140())) {
/* 212 */           if (!"27".equals(ac20.getAae140()) && 
/* 213 */             "1".equalsIgnoreCase(ac20.getEaz132()) && new_aac031.equalsIgnoreCase(old_aac031)) {
/* 214 */             throw new AppException("韬唤璇侊細" + getAae130(((Ac20DTO)list_ac20.get(j)).getAac001()) + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ((Ac20DTO)list_ac20.get(j)).getAae140()) + "宸茬粡瀛樺湪鍙備繚缂磋垂鐘舵€侊細" + CodeManager.getValueByCode("AAC031", ((Ac20DTO)list_ac20.get(j)).getAac031()));
/*     */           }
/* 216 */           ((Ac20DTO)list_ac20.get(j)).setAae031(ac20.getAae031());
/* 217 */           list_ac20_old.add(list_ac20.get(j));
/*     */         }
/* 219 */         else if ("30".equals(ac20.getAae140()) && 
/* 220 */           ac20.getAac001().longValue() == ((Ac20DTO)list_ac20.get(j)).getAac001().longValue() && 
/* 221 */           ac20.getAae140().equalsIgnoreCase(((Ac20DTO)list_ac20.get(j)).getAae140())) {
/* 222 */           if (!"1".equalsIgnoreCase(ac20.getEaz132()) && 
/* 223 */             ac20.getAaz001().longValue() == ((Ac20DTO)list_ac20.get(j)).getAaz001().longValue()) {
/* 224 */             ((Ac20DTO)list_ac20.get(j)).setAae031(ac20.getAae031());
/* 225 */             list_ac20_old.add(list_ac20.get(j));
/*     */           }
/* 227 */           else if ("1".equalsIgnoreCase(ac20.getEaz132()) && 
/* 228 */             ac20.getAaz001().longValue() == ((Ac20DTO)list_ac20.get(j)).getAaz001().longValue()) {
/* 229 */             if (new_aac031.equalsIgnoreCase(old_aac031) && !"130".equals(ac20.getEac066())) {
/* 230 */               throw new AppException("韬唤璇侊細" + getAae130(((Ac20DTO)list_ac20.get(j)).getAac001()) + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ((Ac20DTO)list_ac20.get(j)).getAae140()) + "鍦ㄨ鍗曚綅涓嬪凡缁忓瓨鍦ㄥ弬淇濈即璐圭姸鎬侊細" + CodeManager.getValueByCode("AAC031", ((Ac20DTO)list_ac20.get(j)).getAac031()));
/*     */             }
/* 232 */             ((Ac20DTO)list_ac20.get(j)).setAae031(ac20.getAae031());
/* 233 */             list_ac20_old.add(list_ac20.get(j));
/*     */           
/*     */           }
/* 236 */           else if ("1".equalsIgnoreCase(ac20.getEaz132()) && 
/* 237 */             !new_aac031.equalsIgnoreCase(old_aac031) && 
/* 238 */             !"1".equals(old_aac031)) {
/* 239 */             ((Ac20DTO)list_ac20.get(j)).setAae031(ac20.getAae031());
/* 240 */             list_ac20_old.add(list_ac20.get(j));
/*     */           } 
/*     */         } 
/* 243 */         if ("10".equals(ac20.getAae140()) && 
/* 244 */           "1".equalsIgnoreCase(ac20.getEaz132()) && 
/* 245 */           new_aac031.equalsIgnoreCase(old_aac031) && "1".equals(new_aac031) && 
/* 246 */           "11".equalsIgnoreCase(((Ac20DTO)list_ac20.get(j)).getAae140())) {
/* 247 */           throw new AppException("韬唤璇侊細" + getAae130(((Ac20DTO)list_ac20.get(j)).getAac001()) + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ((Ac20DTO)list_ac20.get(j)).getAae140()) + "宸茬粡瀛樺湪鍙備繚缂磋垂鐘舵€侊細" + CodeManager.getValueByCode("AAC031", ((Ac20DTO)list_ac20.get(j)).getAac031()));
/*     */         }
/* 249 */         if ("11".equals(ac20.getAae140()) && 
/* 250 */           "1".equalsIgnoreCase(ac20.getEaz132()) && 
/* 251 */           new_aac031.equalsIgnoreCase(old_aac031) && "1".equals(new_aac031) && 
/* 252 */           "10".equalsIgnoreCase(((Ac20DTO)list_ac20.get(j)).getAae140())) {
/* 253 */           throw new AppException("韬唤璇侊細" + getAae130(((Ac20DTO)list_ac20.get(j)).getAac001()) + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ((Ac20DTO)list_ac20.get(j)).getAae140()) + "宸茬粡瀛樺湪鍙備繚缂磋垂鐘舵€侊細" + CodeManager.getValueByCode("AAC031", ((Ac20DTO)list_ac20.get(j)).getAac031()));
/*     */         }
/*     */       } 
/*     */     } 
/* 257 */     return list_ac20_old;
/*     */   }
/*     */   
/*     */   private void Relation(Map<Long, Set<String>> map, List<? extends Ea32> list) throws AppException {
/* 261 */     Set<Long> set = map.keySet();
/* 262 */     if (set.isEmpty())
/*     */       return; 
/* 264 */     Iterator<Long> iter = set.iterator();
/* 265 */     if (iter.hasNext()) {
/* 266 */       while (iter.hasNext()) {
/* 267 */         Set<String> set_temp = map.get(iter.next());
/* 268 */         Relation(set_temp, list);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private void Relation(Set<String> set, List<? extends Ea32> list) throws AppException {
/* 274 */     if (list == null || list.size() <= 0)
/*     */       return; 
/* 276 */     for (int i = 0; i < list.size(); i++) {
/* 277 */       Ea32 ea32 = list.get(i);
/* 278 */       if (set.contains(ea32.getEaz126()))
/*     */       {
/* 280 */         switch (Integer.valueOf(ea32.getEaz128()).intValue()) {
/*     */           case 1:
/*     */           case 3:
/* 283 */             if (!set.contains(ea32.getEaz127()))
/* 284 */               throw new AppException("鍙備繚浜? + CodeManager.getValueByCode("AAE140", ea32.getEaz126()) + 
/* 285 */                   "闄╃锛屽繀椤诲弬淇? + CodeManager.getValueByCode("AAE140", ea32.getEaz127()) + "闄╃锛?); 
/*     */             break;
/*     */           case 2:
/* 288 */             if (set.contains(ea32.getEaz127()) && (
/* 289 */               !ea32.getEaz126().equals("10") || !ea32.getEaz127().equals("14"))) {
/* 290 */               throw new AppException("鍙備繚浜? + CodeManager.getValueByCode("AAE140", ea32.getEaz126()) + 
/* 291 */                   "闄╃锛屼笉鑳藉悓鏃跺弬淇? + CodeManager.getValueByCode("AAE140", ea32.getEaz127()) + "闄╃锛?);
/*     */             }
/*     */             break;
/*     */           default:
/* 295 */             throw new AppException("鏃犳闄╃鍏崇郴绫诲瀷锛? + ea32.getEaz128());
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private List<Ac02DTO> getHistoryRelation(Map<Long, Set<String>> map, List<? super Ac02DTO> list) throws AppException {
/* 302 */     double count = 500.0D;
/* 303 */     int begin = 0;
/* 304 */     int end = 500;
/* 305 */     if (list == null || list.size() < 1)
/* 306 */       return null; 
/* 307 */     List<Long> list_aac001 = new ArrayList<Long>();
/* 308 */     for (int i = 0; i < list.size(); i++) {
/* 309 */       if (!list_aac001.contains(((Ac02)list.get(i)).getAac001()))
/* 310 */         list_aac001.add(((Ac02)list.get(i)).getAac001()); 
/*     */     } 
/* 312 */     if (list_aac001.size() < 1) {
/* 313 */       return null;
/*     */     }
/* 315 */     HBSession session = HBUtil.getHBSession();
/* 316 */     List<Ac02> ac02_list = new ArrayList<Ac02>();
/* 317 */     String sql = "from Ac02 where aac001 in (:aac001)";
/* 318 */     Query query = session.createQuery(sql);
/* 319 */     int j = (int)Math.ceil(list_aac001.size() / 500.0D);
/* 320 */     for (int k = 0; k < j; k++) {
/* 321 */       if (k == j - 1) {
/* 322 */         query.setParameterList("aac001", list_aac001.subList(begin, list_aac001.size()));
/*     */       } else {
/* 324 */         query.setParameterList("aac001", list_aac001.subList(begin, end));
/* 325 */       }  List<Ac02> temp = query.list();
/* 326 */       if (temp != null && temp.size() > 0)
/* 327 */         ac02_list.addAll(temp); 
/* 328 */       begin = (int)(begin + 500.0D);
/* 329 */       end = begin + 500;
/*     */     } 
/* 331 */     if (ac02_list == null || ac02_list.isEmpty())
/* 332 */       return null; 
/* 333 */     List<Ac02DTO> list_ac02dto = new ArrayList<Ac02DTO>();
/* 334 */     for (int m = 0; m < ac02_list.size(); m++) {
/* 335 */       Ac02DTO ac02dto = new Ac02DTO();
/* 336 */       CopyIgnoreProperty.copy(ac02_list.get(m), ac02dto);
/* 337 */       list_ac02dto.add(ac02dto);
/*     */     } 
/*     */     
/* 340 */     return checkAc02(list, list_ac02dto, map);
/*     */   }
/*     */   
/*     */   private List<Ac02DTO> checkAc02(List<? super Ac02DTO> list, List<Ac02DTO> list_ac02, Map<Long, Set<String>> map) throws AppException {
/* 344 */     if (list_ac02 == null || list_ac02.size() < 1)
/* 345 */       return null; 
/* 346 */     List<Ac02DTO> list_ac02_old = new ArrayList<Ac02DTO>();
/* 347 */     for (int i = 0; i < list.size(); i++) {
/* 348 */       Ac02DTO ac02 = list.get(i);
/* 349 */       if (list_ac02 != null && !list_ac02.isEmpty())
/*     */       {
/* 351 */         for (int j = 0; j < list_ac02.size(); j++) {
/* 352 */           if (((Ac02DTO)list_ac02.get(j)).getAac001().longValue() == ac02.getAac001().longValue() && (
/* 353 */             (Ac02DTO)list_ac02.get(j)).getAae140().equalsIgnoreCase(ac02.getAae140())) {
/* 354 */             if ("1".equalsIgnoreCase(ac02.getEaz132()) && ac02.getAac008().equalsIgnoreCase(((Ac02DTO)list_ac02.get(j)).getAac008())) {
/* 355 */               throw new AppException("韬唤璇侊細" + getAae130(((Ac02DTO)list_ac02.get(j)).getAac001()) + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ((Ac02DTO)list_ac02.get(j)).getAae140()) + "瀛樺湪鍙備繚鐘舵€侊細" + CodeManager.getValueByCode("AAC008", ((Ac02DTO)list_ac02.get(j)).getAac008()));
/*     */             }
/* 357 */             ((Ac02DTO)list_ac02.get(j)).setAae031(ac02.getAae031());
/* 358 */             list_ac02_old.add(list_ac02.get(j));
/*     */           } 
/* 360 */           if ("1".equalsIgnoreCase(ac02.getEaz132()) && ((Ac02DTO)list_ac02.get(j)).getAac001().longValue() == ac02.getAac001().longValue() && 
/* 361 */             "1".equalsIgnoreCase(((Ac02DTO)list_ac02.get(j)).getAac008()))
/* 362 */             if (!map.containsKey(((Ac02DTO)list_ac02.get(j)).getAac001())) {
/* 363 */               Set<String> set = new HashSet<String>();
/* 364 */               set.add(((Ac02DTO)list_ac02.get(j)).getAae140());
/* 365 */               map.put(((Ac02DTO)list_ac02.get(j)).getAac001(), set);
/*     */             }
/* 367 */             else if (!((Set)map.get(((Ac02DTO)list_ac02.get(j)).getAac001())).contains(((Ac02DTO)list_ac02.get(j)).getAae140())) {
/* 368 */               ((Set<String>)map.get(((Ac02DTO)list_ac02.get(j)).getAac001())).add(((Ac02DTO)list_ac02.get(j)).getAae140());
/*     */             }  
/*     */         } 
/*     */       }
/*     */     } 
/* 373 */     return list_ac02_old;
/*     */   }
/*     */   
/*     */   private void getNowRelation(Map<Long, Set<String>> map, List<? super Ac02DTO> list) throws AppException {
/* 377 */     for (int i = 0; i < list.size(); i++) {
/* 378 */       Ac02 ac02 = new Ac02();
/* 379 */       ac02 = (Ac02)list.get(i);
/* 380 */       if (!"2".equals(ac02.getAac008()) && !"2".equals(ac02.getEaz132()))
/*     */       {
/* 382 */         if (!map.containsKey(ac02.getAac001())) {
/* 383 */           Set<String> set = new HashSet<String>();
/* 384 */           set.add(ac02.getAae140());
/* 385 */           map.put(ac02.getAac001(), set);
/*     */         } else {
/* 387 */           if (((Set)map.get(ac02.getAac001())).contains(ac02.getAae140()))
/* 388 */             throw new AppException("韬唤璇侊細" + getAae130(ac02.getAac001()) + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ac02.getAae140()) + "宸插弬淇?"); 
/* 389 */           ((Set<String>)map.get(ac02.getAac001())).add(ac02.getAae140());
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private final List<Ea32> getEa32(String eac066) throws AppException {
/* 400 */     HBSession session = HBUtil.getHBSession();
/* 401 */     Query query = session.createQuery("from Ea32 where eac066 =:eac066");
/* 402 */     query.setString("eac066", eac066);
/* 403 */     List<Ea32> list_ea32 = query.list();
/* 404 */     return list_ea32;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\bs\InsuranceRelation2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
