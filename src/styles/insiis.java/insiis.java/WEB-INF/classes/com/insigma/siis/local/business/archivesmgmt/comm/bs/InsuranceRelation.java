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
/*     */ public class InsuranceRelation
/*     */   implements InsuranceRelationInterFace
/*     */ {
/*     */   public KeyAndValueDTO<List<Ac02DTO>, List<Ac20DTO>> Relation(InsuranceRelationDTO dto, String eac066) throws AppException {
/*  46 */     if (dto == null || ((dto.getAc02() == null || dto.getAc02().size() < 1) && (
/*  47 */       dto.getAc20() == null || dto.getAc20().size() < 1)))
/*  48 */       return null; 
/*  49 */     List<? super Ac02DTO> listac02 = dto.getAc02();
/*  50 */     List<? super Ac20DTO> listac20 = dto.getAc20();
/*     */     
/*  52 */     Ac01 ac01 = new Ac01();
/*     */     
/*  54 */     if (listac02 != null && listac02.size() > 0) {
/*  55 */       for (int i = 0; i < listac02.size(); i++) {
/*  56 */         Ac02 ac02 = new Ac02();
/*  57 */         Ac02 ac02_old = null;
/*  58 */         ac02 = (Ac02)listac02.get(i);
/*  59 */         ac01 = (Ac01)HBUtil.getHBSession().load(Ac01.class, ac02.getAac001());
/*  60 */         if (ac02_old != null && 
/*  61 */           !ac02.getAac008().equals(ac02_old.getAac008())) {
/*  62 */           throw new AppException("鍚屼竴鎵规锛屼釜浜哄弬淇濈姸鎬佸繀椤讳竴鑷达紒");
/*     */         }
/*  64 */         ac02_old = ac02;
/*     */       } 
/*     */     }
/*  67 */     if (listac20 != null && listac20.size() > 0) {
/*  68 */       for (int i = 0; i < listac20.size(); i++) {
/*  69 */         Ac20 ac20 = new Ac20();
/*  70 */         Ac20 ac20_old = null;
/*  71 */         ac20 = (Ac20)listac20.get(i);
/*  72 */         if (ac20_old != null && 
/*  73 */           !ac20.getAac031().equals(ac20_old.getAac031())) {
/*  74 */           throw new AppException("鍚屼竴鎵规锛屼釜浜虹即璐圭姸鎬佸繀椤讳竴鑷达紒");
/*     */         }
/*  76 */         ac20_old = ac20;
/*     */       } 
/*     */     }
/*  79 */     Map<Long, Set<String>> map = new TreeMap<Long, Set<String>>();
/*  80 */     List<Ac20DTO> list_ac20_old = getAc20(listac20);
/*  81 */     List<Ac02DTO> list_ac02_old = getHistoryRelation(map, listac02);
/*  82 */     KeyAndValueDTO<List<Ac02DTO>, List<Ac20DTO>> kandv_dto = new KeyAndValueDTO(list_ac02_old, list_ac20_old);
/*  83 */     if (listac02 != null && listac02.size() > 0 && 
/*  84 */       "1".equals(((Ac02)listac02.get(0)).getAac008()) && "1".equals(((Ac02)listac02.get(0)).getEaz132())) {
/*  85 */       getNowRelation(map, listac02);
/*  86 */       List<Ea32> list_ea32 = getEa32(eac066);
/*  87 */       if (list_ea32 == null || list_ea32.size() <= 0) {
/*  88 */         return kandv_dto;
/*     */       }
/*  90 */       if (ac01.getAaa029().equals("1")) {
/*  91 */         Relation(map, list_ea32);
/*     */       }
/*     */     } 
/*     */     
/*  95 */     return kandv_dto;
/*     */   }
/*     */ 
/*     */   
/*     */   private List<Ac20DTO> getAc20(List<? super Ac20DTO> list) throws AppException {
/* 100 */     HBSession session = HBUtil.getHBSession();
/* 101 */     List<Ac20DTO> list_ac20dto = null;
/* 102 */     double count = 2.0D;
/* 103 */     int begin = 0;
/* 104 */     int end = 2;
/* 105 */     if (list == null || list.size() < 1)
/* 106 */       return null; 
/* 107 */     List<Long> list_aac001 = new ArrayList<Long>();
/* 108 */     List<String> list_aae140 = new ArrayList<String>();
/* 109 */     for (int i = 0; i < list.size(); i++) {
/* 110 */       if (!list_aac001.contains(((Ac20)list.get(i)).getAac001()))
/* 111 */         list_aac001.add(((Ac20)list.get(i)).getAac001()); 
/* 112 */       if (!list_aae140.contains(((Ac20)list.get(i)).getAae140()))
/* 113 */         list_aae140.add(((Ac20)list.get(i)).getAae140()); 
/* 114 */       if ("11".equals(((Ac20)list.get(i)).getAae140()))
/* 115 */         list_aae140.add("10"); 
/* 116 */       if ("10".equals(((Ac20)list.get(i)).getAae140()))
/* 117 */         list_aae140.add("11"); 
/*     */     } 
/* 119 */     if (list_aac001.size() < 1 || list_aae140.size() < 1)
/* 120 */       return null; 
/* 121 */     List<Ac20> ac20_list = new ArrayList<Ac20>();
/* 122 */     String sql = "from Ac20 where aac001 in (:aac001) and aae140 in (:aae140)";
/* 123 */     Query query = session.createQuery(sql);
/* 124 */     int j = (int)Math.ceil(list_aac001.size() / 2.0D); int k;
/* 125 */     for (k = 0; k < j; k++) {
/* 126 */       if (k == j - 1) {
/* 127 */         query.setParameterList("aac001", list_aac001.subList(begin, list_aac001.size()));
/*     */       } else {
/* 129 */         query.setParameterList("aac001", list_aac001.subList(begin, end));
/* 130 */       }  query.setParameterList("aae140", list_aae140);
/* 131 */       List<Ac20> temp = query.list();
/* 132 */       if (temp != null && temp.size() > 0)
/* 133 */         ac20_list.addAll(temp); 
/* 134 */       begin = (int)(begin + 2.0D);
/* 135 */       end = begin + 2;
/*     */     } 
/* 137 */     if (ac20_list == null || ac20_list.isEmpty())
/* 138 */       return null; 
/* 139 */     list_ac20dto = new ArrayList<Ac20DTO>();
/* 140 */     for (k = 0; k < ac20_list.size(); k++) {
/* 141 */       Ac20DTO ac20dto = new Ac20DTO();
/* 142 */       CopyIgnoreProperty.copy(ac20_list.get(k), ac20dto);
/* 143 */       list_ac20dto.add(ac20dto);
/*     */     } 
/* 145 */     ac20_list = null;
/* 146 */     return checkAc20(list, list_ac20dto);
/*     */   }
/*     */   private String getAae130(Long aac001) throws AppException {
/* 149 */     HBSession session = HBUtil.getHBSession();
/* 150 */     return ((Ac01)session.load(Ac01.class, aac001)).getAae135();
/*     */   }
/*     */   private List<Ac20DTO> checkAc20(List<? super Ac20DTO> list, List<Ac20DTO> list_ac20) throws AppException {
/* 153 */     if (list_ac20 == null || list_ac20.size() < 1)
/* 154 */       return null; 
/* 155 */     List<Ac20DTO> list_ac20_old = new ArrayList<Ac20DTO>();
/* 156 */     for (int i = 0; i < list.size(); i++) {
/* 157 */       Ac20DTO ac20 = list.get(i);
/* 158 */       String new_aac031 = ac20.getAac031();
/* 159 */       if ("2".equals(ac20.getAac031()))
/* 160 */         new_aac031 = "1"; 
/* 161 */       for (int j = 0; j < list_ac20.size(); j++) {
/* 162 */         String old_aac031 = ((Ac20DTO)list_ac20.get(j)).getAac031();
/* 163 */         if ("2".equals(((Ac20DTO)list_ac20.get(j)).getAac031()))
/* 164 */           old_aac031 = "1"; 
/* 165 */         if (!"30".equals(ac20.getAae140()) && 
/* 166 */           ac20.getAac001().longValue() == ((Ac20DTO)list_ac20.get(j)).getAac001().longValue() && 
/* 167 */           ac20.getAae140().equalsIgnoreCase(((Ac20DTO)list_ac20.get(j)).getAae140())) {
/* 168 */           if (!"27".equals(ac20.getAae140()) && 
/* 169 */             "1".equalsIgnoreCase(ac20.getEaz132()) && new_aac031.equalsIgnoreCase(old_aac031)) {
/* 170 */             throw new AppException("韬唤璇侊細" + getAae130(((Ac20DTO)list_ac20.get(j)).getAac001()) + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ((Ac20DTO)list_ac20.get(j)).getAae140()) + "宸茬粡瀛樺湪鍙備繚缂磋垂鐘舵€侊細" + CodeManager.getValueByCode("AAC031", ((Ac20DTO)list_ac20.get(j)).getAac031()));
/*     */           }
/* 172 */           ((Ac20DTO)list_ac20.get(j)).setAae031(ac20.getAae031());
/* 173 */           list_ac20_old.add(list_ac20.get(j));
/*     */         }
/* 175 */         else if ("30".equals(ac20.getAae140()) && 
/* 176 */           ac20.getAac001().longValue() == ((Ac20DTO)list_ac20.get(j)).getAac001().longValue() && 
/* 177 */           ac20.getAae140().equalsIgnoreCase(((Ac20DTO)list_ac20.get(j)).getAae140())) {
/* 178 */           if (!"1".equalsIgnoreCase(ac20.getEaz132()) && 
/* 179 */             ac20.getAaz001().longValue() == ((Ac20DTO)list_ac20.get(j)).getAaz001().longValue()) {
/* 180 */             ((Ac20DTO)list_ac20.get(j)).setAae031(ac20.getAae031());
/* 181 */             list_ac20_old.add(list_ac20.get(j));
/*     */           }
/* 183 */           else if ("1".equalsIgnoreCase(ac20.getEaz132()) && 
/* 184 */             ac20.getAaz001().longValue() == ((Ac20DTO)list_ac20.get(j)).getAaz001().longValue()) {
/* 185 */             if (new_aac031.equalsIgnoreCase(old_aac031)) {
/* 186 */               throw new AppException("韬唤璇侊細" + getAae130(((Ac20DTO)list_ac20.get(j)).getAac001()) + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ((Ac20DTO)list_ac20.get(j)).getAae140()) + "鍦ㄨ鍗曚綅涓嬪凡缁忓瓨鍦ㄥ弬淇濈即璐圭姸鎬侊細" + CodeManager.getValueByCode("AAC031", ((Ac20DTO)list_ac20.get(j)).getAac031()));
/*     */             }
/* 188 */             ((Ac20DTO)list_ac20.get(j)).setAae031(ac20.getAae031());
/* 189 */             list_ac20_old.add(list_ac20.get(j));
/*     */           
/*     */           }
/* 192 */           else if ("1".equalsIgnoreCase(ac20.getEaz132()) && 
/* 193 */             !new_aac031.equalsIgnoreCase(old_aac031) && 
/* 194 */             !"1".equals(old_aac031)) {
/* 195 */             ((Ac20DTO)list_ac20.get(j)).setAae031(ac20.getAae031());
/* 196 */             list_ac20_old.add(list_ac20.get(j));
/*     */           } 
/*     */         } 
/* 199 */         if ("10".equals(ac20.getAae140()) && 
/* 200 */           "1".equalsIgnoreCase(ac20.getEaz132()) && 
/* 201 */           new_aac031.equalsIgnoreCase(old_aac031) && "1".equals(new_aac031) && 
/* 202 */           "11".equalsIgnoreCase(((Ac20DTO)list_ac20.get(j)).getAae140())) {
/* 203 */           throw new AppException("韬唤璇侊細" + getAae130(((Ac20DTO)list_ac20.get(j)).getAac001()) + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ((Ac20DTO)list_ac20.get(j)).getAae140()) + "宸茬粡瀛樺湪鍙備繚缂磋垂鐘舵€侊細" + CodeManager.getValueByCode("AAC031", ((Ac20DTO)list_ac20.get(j)).getAac031()));
/*     */         }
/* 205 */         if ("11".equals(ac20.getAae140()) && 
/* 206 */           "1".equalsIgnoreCase(ac20.getEaz132()) && 
/* 207 */           new_aac031.equalsIgnoreCase(old_aac031) && "1".equals(new_aac031) && 
/* 208 */           "10".equalsIgnoreCase(((Ac20DTO)list_ac20.get(j)).getAae140())) {
/* 209 */           throw new AppException("韬唤璇侊細" + getAae130(((Ac20DTO)list_ac20.get(j)).getAac001()) + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ((Ac20DTO)list_ac20.get(j)).getAae140()) + "宸茬粡瀛樺湪鍙備繚缂磋垂鐘舵€侊細" + CodeManager.getValueByCode("AAC031", ((Ac20DTO)list_ac20.get(j)).getAac031()));
/*     */         }
/*     */       } 
/*     */     } 
/* 213 */     return list_ac20_old;
/*     */   }
/*     */   
/*     */   private void Relation(Map<Long, Set<String>> map, List<? extends Ea32> list) throws AppException {
/* 217 */     Set<Long> set = map.keySet();
/* 218 */     if (set.isEmpty())
/*     */       return; 
/* 220 */     Iterator<Long> iter = set.iterator();
/* 221 */     if (iter.hasNext()) {
/* 222 */       while (iter.hasNext()) {
/* 223 */         Set<String> set_temp = map.get(iter.next());
/* 224 */         Relation(set_temp, list);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   private void Relation(Set<String> set, List<? extends Ea32> list) throws AppException {
/* 230 */     if (list == null || list.size() <= 0)
/*     */       return; 
/* 232 */     for (int i = 0; i < list.size(); i++) {
/* 233 */       Ea32 ea32 = list.get(i);
/* 234 */       if (set.contains(ea32.getEaz126()))
/*     */       {
/* 236 */         switch (Integer.valueOf(ea32.getEaz128()).intValue()) {
/*     */           case 1:
/*     */           case 3:
/* 239 */             if (!set.contains(ea32.getEaz127()))
/* 240 */               throw new AppException("鍙備繚浜? + CodeManager.getValueByCode("AAE140", ea32.getEaz126()) + 
/* 241 */                   "闄╃锛屽繀椤诲弬淇? + CodeManager.getValueByCode("AAE140", ea32.getEaz127()) + "闄╃锛?); 
/*     */             break;
/*     */           case 2:
/* 244 */             if (set.contains(ea32.getEaz127()) && (
/* 245 */               !ea32.getEaz126().equals("10") || !ea32.getEaz127().equals("14"))) {
/* 246 */               throw new AppException("鍙備繚浜? + CodeManager.getValueByCode("AAE140", ea32.getEaz126()) + 
/* 247 */                   "闄╃锛屼笉鑳藉悓鏃跺弬淇? + CodeManager.getValueByCode("AAE140", ea32.getEaz127()) + "闄╃锛?);
/*     */             }
/*     */             break;
/*     */           default:
/* 251 */             throw new AppException("鏃犳闄╃鍏崇郴绫诲瀷锛? + ea32.getEaz128());
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   private List<Ac02DTO> getHistoryRelation(Map<Long, Set<String>> map, List<? super Ac02DTO> list) throws AppException {
/* 258 */     double count = 500.0D;
/* 259 */     int begin = 0;
/* 260 */     int end = 500;
/* 261 */     if (list == null || list.size() < 1)
/* 262 */       return null; 
/* 263 */     List<Long> list_aac001 = new ArrayList<Long>();
/* 264 */     for (int i = 0; i < list.size(); i++) {
/* 265 */       if (!list_aac001.contains(((Ac02)list.get(i)).getAac001()))
/* 266 */         list_aac001.add(((Ac02)list.get(i)).getAac001()); 
/*     */     } 
/* 268 */     if (list_aac001.size() < 1) {
/* 269 */       return null;
/*     */     }
/* 271 */     HBSession session = HBUtil.getHBSession();
/* 272 */     List<Ac02> ac02_list = new ArrayList<Ac02>();
/* 273 */     String sql = "from Ac02 where aac001 in (:aac001)";
/* 274 */     Query query = session.createQuery(sql);
/* 275 */     int j = (int)Math.ceil(list_aac001.size() / 500.0D);
/* 276 */     for (int k = 0; k < j; k++) {
/* 277 */       if (k == j - 1) {
/* 278 */         query.setParameterList("aac001", list_aac001.subList(begin, list_aac001.size()));
/*     */       } else {
/* 280 */         query.setParameterList("aac001", list_aac001.subList(begin, end));
/* 281 */       }  List<Ac02> temp = query.list();
/* 282 */       if (temp != null && temp.size() > 0)
/* 283 */         ac02_list.addAll(temp); 
/* 284 */       begin = (int)(begin + 500.0D);
/* 285 */       end = begin + 500;
/*     */     } 
/* 287 */     if (ac02_list == null || ac02_list.isEmpty())
/* 288 */       return null; 
/* 289 */     List<Ac02DTO> list_ac02dto = new ArrayList<Ac02DTO>();
/* 290 */     for (int m = 0; m < ac02_list.size(); m++) {
/* 291 */       Ac02DTO ac02dto = new Ac02DTO();
/* 292 */       CopyIgnoreProperty.copy(ac02_list.get(m), ac02dto);
/* 293 */       list_ac02dto.add(ac02dto);
/*     */     } 
/*     */     
/* 296 */     return checkAc02(list, list_ac02dto, map);
/*     */   }
/*     */   
/*     */   private List<Ac02DTO> checkAc02(List<? super Ac02DTO> list, List<Ac02DTO> list_ac02, Map<Long, Set<String>> map) throws AppException {
/* 300 */     if (list_ac02 == null || list_ac02.size() < 1)
/* 301 */       return null; 
/* 302 */     List<Ac02DTO> list_ac02_old = new ArrayList<Ac02DTO>();
/* 303 */     for (int i = 0; i < list.size(); i++) {
/* 304 */       Ac02DTO ac02 = list.get(i);
/* 305 */       if (list_ac02 != null && !list_ac02.isEmpty())
/*     */       {
/* 307 */         for (int j = 0; j < list_ac02.size(); j++) {
/* 308 */           if (((Ac02DTO)list_ac02.get(j)).getAac001().longValue() == ac02.getAac001().longValue() && (
/* 309 */             (Ac02DTO)list_ac02.get(j)).getAae140().equalsIgnoreCase(ac02.getAae140())) {
/* 310 */             if ("1".equalsIgnoreCase(ac02.getEaz132()) && ac02.getAac008().equalsIgnoreCase(((Ac02DTO)list_ac02.get(j)).getAac008())) {
/* 311 */               throw new AppException("韬唤璇侊細" + getAae130(((Ac02DTO)list_ac02.get(j)).getAac001()) + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ((Ac02DTO)list_ac02.get(j)).getAae140()) + "瀛樺湪鍙備繚鐘舵€侊細" + CodeManager.getValueByCode("AAC008", ((Ac02DTO)list_ac02.get(j)).getAac008()));
/*     */             }
/* 313 */             ((Ac02DTO)list_ac02.get(j)).setAae031(ac02.getAae031());
/* 314 */             list_ac02_old.add(list_ac02.get(j));
/*     */           } 
/* 316 */           if ("1".equalsIgnoreCase(ac02.getEaz132()) && ((Ac02DTO)list_ac02.get(j)).getAac001().longValue() == ac02.getAac001().longValue() && 
/* 317 */             "1".equalsIgnoreCase(((Ac02DTO)list_ac02.get(j)).getAac008()))
/* 318 */             if (!map.containsKey(((Ac02DTO)list_ac02.get(j)).getAac001())) {
/* 319 */               Set<String> set = new HashSet<String>();
/* 320 */               set.add(((Ac02DTO)list_ac02.get(j)).getAae140());
/* 321 */               map.put(((Ac02DTO)list_ac02.get(j)).getAac001(), set);
/*     */             }
/* 323 */             else if (!((Set)map.get(((Ac02DTO)list_ac02.get(j)).getAac001())).contains(((Ac02DTO)list_ac02.get(j)).getAae140())) {
/* 324 */               ((Set<String>)map.get(((Ac02DTO)list_ac02.get(j)).getAac001())).add(((Ac02DTO)list_ac02.get(j)).getAae140());
/*     */             }  
/*     */         } 
/*     */       }
/*     */     } 
/* 329 */     return list_ac02_old;
/*     */   }
/*     */   
/*     */   private void getNowRelation(Map<Long, Set<String>> map, List<? super Ac02DTO> list) throws AppException {
/* 333 */     for (int i = 0; i < list.size(); i++) {
/* 334 */       Ac02 ac02 = new Ac02();
/* 335 */       ac02 = (Ac02)list.get(i);
/* 336 */       if (!"2".equals(ac02.getAac008()) && !"2".equals(ac02.getEaz132()))
/*     */       {
/* 338 */         if (!map.containsKey(ac02.getAac001())) {
/* 339 */           Set<String> set = new HashSet<String>();
/* 340 */           set.add(ac02.getAae140());
/* 341 */           map.put(ac02.getAac001(), set);
/*     */         } else {
/* 343 */           if (((Set)map.get(ac02.getAac001())).contains(ac02.getAae140()))
/* 344 */             throw new AppException("韬唤璇侊細" + getAae130(ac02.getAac001()) + "闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", ac02.getAae140()) + "宸插弬淇?"); 
/* 345 */           ((Set<String>)map.get(ac02.getAac001())).add(ac02.getAae140());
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
/* 356 */     HBSession session = HBUtil.getHBSession();
/* 357 */     Query query = session.createQuery("from Ea32 where eac066 =:eac066");
/* 358 */     query.setString("eac066", eac066);
/* 359 */     List<Ea32> list_ea32 = query.list();
/* 360 */     return list_ea32;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\bs\InsuranceRelation.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
