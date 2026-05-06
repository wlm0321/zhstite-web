/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.resourcesregister.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.resourcesregister.entity.Dc01;
/*     */ import com.insigma.siis.local.business.archivesmgmt.resourcesregister.entity.Dc02;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.module.insuredmgmt.resourcesregister.CheckDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.resourcesregister.RegisterDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RegisterBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<String, String>> checkUserArea(String aae011, String area) {
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*  31 */     List<Aa10> list_aa10 = sess.createQuery("select b from SysUserArea a, Aa10 b, Sysuser c where a.areaid = b.aaa102  and b.aaa100='" + 
/*  32 */         area + "' and b.aae100='1'  and a.userid = c.userid and c.username = '" + aae011 + "'").list();
/*  33 */     List<KeyAndValueDTO<String, String>> list = new ArrayList<KeyAndValueDTO<String, String>>();
/*  34 */     if (list_aa10.size() > 0)
/*     */     {
/*  36 */       for (int i = 0; i < list_aa10.size(); i++) {
/*     */         
/*  38 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*  39 */         dto.setKey(((Aa10)list_aa10.get(i)).getAaa102());
/*  40 */         dto.setValue(((Aa10)list_aa10.get(i)).getAaa103());
/*  41 */         list.add(dto);
/*     */       } 
/*     */     }
/*  44 */     return list;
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
/*     */   public List<KeyAndValueDTO<String, String>> linkageArea(String type, String aaa102, String aae011) {
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*  57 */     List<Aa10> list_aa10 = sess.createQuery("select b from SysUserArea a, Aa10 b, Sysuser c where a.areaid = b.aaa102  and b.aaa100='" + 
/*  58 */         type + "'and aaa102 like'" + aaa102 + "%' and b.aae100='1'  and a.userid = c.userid and c.username = '" + aae011 + "'").list();
/*  59 */     List<KeyAndValueDTO<String, String>> list = new ArrayList<KeyAndValueDTO<String, String>>();
/*  60 */     if (list_aa10.size() > 0)
/*     */     {
/*  62 */       for (int i = 0; i < list_aa10.size(); i++) {
/*     */         
/*  64 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/*  65 */         dto.setKey(((Aa10)list_aa10.get(i)).getAaa102());
/*  66 */         dto.setValue(((Aa10)list_aa10.get(i)).getAaa103());
/*  67 */         list.add(dto);
/*     */       } 
/*     */     }
/*  70 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RegisterDTO getBassicMess(String aac002) throws AppException {
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     RegisterDTO dto = new RegisterDTO();
/*  83 */     List<Dc02> list_dc02 = sess.createQuery("from Dc02 a where a.aac002=:aac002 order by a.aaz308 desc").setString("aac002", aac002).list();
/*  84 */     if (list_dc02.size() > 0) {
/*     */       
/*  86 */       if (((Dc02)list_dc02.get(0)).getAae016().equals("0") || ((Dc02)list_dc02.get(0)).getAae016().equals("1"))
/*     */       {
/*     */         
/*  89 */         CopyIgnoreProperty.copy(list_dc02.get(0), dto);
/*  90 */         dto.setDjbj("1");
/*     */       
/*     */       }
/*  93 */       else if (((Dc02)list_dc02.get(0)).getAae016().equals("2"))
/*     */       {
/*     */         
/*  96 */         CopyIgnoreProperty.copy(list_dc02.get(0), dto);
/*  97 */         dto.setDjbj("2");
/*     */       }
/*     */     
/*     */     }
/*     */     else {
/*     */       
/* 103 */       List<Dc01> list = sess.createQuery("from Dc01 a where a.aac002='" + aac002 + "'").list();
/*     */       
/* 105 */       if (list.size() > 0) {
/*     */         
/* 107 */         CopyIgnoreProperty.copy(list.get(0), dto);
/* 108 */         dto.setDjbj("0");
/* 109 */         if (dto.getSqmcbdc() != null && dto.getSqmcbdc() != "" && dto.getSqmcbdc().equals("1"))
/*     */         {
/* 111 */           dto.setDcdj("璇峰皢姝や汉淇℃伅鍚屾椂褰曞叆鐪佸叏姘戝弬淇濈櫥璁扮郴缁燂紒");
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 116 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> queryArea(String type, String aaa102) {
/* 127 */     HBSession sess = HBUtil.getHBSession();
/* 128 */     List<Aa10> list_aa10 = sess.createQuery("from Aa10 where aaa100='" + type + "' and aaa102 like'" + aaa102 + "%'").list();
/* 129 */     List<KeyAndValueDTO<String, String>> list = new ArrayList<KeyAndValueDTO<String, String>>();
/* 130 */     if (list_aa10.size() > 0)
/*     */     {
/* 132 */       for (int i = 0; i < list_aa10.size(); i++) {
/*     */         
/* 134 */         KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 135 */         dto.setKey(((Aa10)list_aa10.get(i)).getAaa102());
/* 136 */         dto.setValue(((Aa10)list_aa10.get(i)).getAaa103());
/* 137 */         list.add(dto);
/*     */       } 
/*     */     }
/* 140 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RegisterDTO getUnCheck(String aac002) throws AppException {
/* 151 */     HBSession sess = HBUtil.getHBSession();
/* 152 */     List<Dc01> list = sess.createQuery("select a from Dc02 a, Aa50 b, Ae02 c where a.aaz308 = b.aaz308  and b.aaz002 = c.aaz002 and a.aae016='0' and a.aac002='" + 
/* 153 */         aac002 + "' order by a.aaz308 desc").list();
/* 154 */     RegisterDTO dto = new RegisterDTO();
/* 155 */     if (list.size() > 0) {
/*     */       
/* 157 */       CopyIgnoreProperty.copy(list.get(0), dto);
/*     */ 
/*     */       
/* 160 */       if (dto.getSqmcbdc() != null && dto.getSqmcbdc() != "" && dto.getSqmcbdc().equals("1"))
/*     */       {
/* 162 */         dto.setDcdj("璇峰皢姝や汉淇℃伅鍚屾椂褰曞叆鐪佸叏姘戝弬淇濈櫥璁扮郴缁燂紒");
/*     */       }
/* 164 */       return dto;
/*     */     } 
/*     */ 
/*     */     
/* 168 */     throw new AppException("浜哄憳鏈櫥璁帮紒");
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
/*     */ 
/*     */   
/*     */   public RegisterDTO getChangeMess(String aac002) throws AppException {
/* 182 */     HBSession sess = HBUtil.getHBSession();
/* 183 */     List<Dc02> list = sess.createQuery("select a from Dc02 a where a.aac002='" + aac002 + "'  order by a.aaz308 desc").list();
/* 184 */     RegisterDTO dto = new RegisterDTO();
/* 185 */     if (list.size() > 0) {
/*     */       
/* 187 */       if (((Dc02)list.get(0)).getAae016().equals("0") || ((Dc02)list.get(0)).getAae016().equals("2"))
/*     */       {
/* 189 */         throw new AppException("璇ヤ汉鍛樻湁淇敼鏈鏍哥殑椤圭洰鎴栬€呰浜哄憳鐧昏瀹℃牳涓嶉€氳繃锛?);
/*     */       }
/*     */ 
/*     */       
/* 193 */       CopyIgnoreProperty.copy(list.get(0), dto);
/*     */       
/* 195 */       if (dto.getSqmcbdc() != null && dto.getSqmcbdc() != "" && dto.getSqmcbdc().equals("1"))
/*     */       {
/* 197 */         dto.setDcdj("璇峰皢姝や汉淇℃伅鍚屾椂褰曞叆鐪佸叏姘戝弬淇濈櫥璁扮郴缁燂紒");
/*     */       }
/* 199 */       return dto;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 205 */     throw new AppException("浜哄憳鏈櫥璁帮紒");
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
/*     */ 
/*     */   
/*     */   public RegisterDTO getUnCheckChangeMess(String aac002) throws AppException {
/* 219 */     HBSession sess = HBUtil.getHBSession();
/* 220 */     List<Dc02> list = sess.createQuery("select a from Dc02 a, Aa50 b, Ae02 c where a.aaz308 = b.aaz308  and b.aaz002 = c.aaz002 and c.aaa121 = 'A40013'  and a.aac002='" + 
/* 221 */         aac002 + "' order by a.aaz308 desc").list();
/* 222 */     RegisterDTO dto = new RegisterDTO();
/* 223 */     if (list.size() > 0) {
/*     */       
/* 225 */       if (!((Dc02)list.get(0)).getAae016().equals("0"))
/*     */       {
/* 227 */         throw new AppException("璇ヤ汉鍛樹慨鏀瑰凡瀹℃牳鎴栬€呮湭杩涜淇敼鎿嶄綔锛?);
/*     */       }
/* 229 */       CopyIgnoreProperty.copy(list.get(0), dto);
/*     */       
/* 231 */       if (dto.getSqmcbdc() != null && dto.getSqmcbdc() != "" && dto.getSqmcbdc().equals("1"))
/*     */       {
/* 233 */         dto.setDcdj("璇峰皢姝や汉淇℃伅鍚屾椂褰曞叆鐪佸叏姘戝弬淇濈櫥璁扮郴缁燂紒");
/*     */       }
/* 235 */       return dto;
/*     */     } 
/*     */ 
/*     */     
/* 239 */     throw new AppException("浜哄憳鏈櫥璁版垨鑰呯櫥璁颁负瀹℃牳锛?);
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
/*     */ 
/*     */   
/*     */   public Long save(RegisterDTO dto) throws AppException {
/* 253 */     HBSession sess = HBUtil.getHBSession();
/* 254 */     List<Dc02> list_dc02 = sess.createQuery("from Dc02 a where a.aac002=:aac002 and a.aae016!='2' order by a.aaz308 desc").setString("aac002", dto.getAac002()).list();
/* 255 */     if (list_dc02.size() > 0)
/*     */     {
/* 257 */       throw new AppException("璇ヤ汉鍛樺凡鐧昏锛?);
/*     */     }
/*     */ 
/*     */     
/* 261 */     Dc02 dc02 = new Dc02();
/* 262 */     Long aaz002 = BusinessLogBS.initializeBusLog("A40012", "1");
/* 263 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "DC02");
/* 264 */     dc02.setAaz308(aaz308);
/* 265 */     CopyIgnoreProperty.copy(dto, dc02);
/* 266 */     dc02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 267 */     SysCal syscal = new SysCal();
/* 268 */     dc02.setAae036(syscal.getSysdate());
/* 269 */     dc02.setAae016("0");
/* 270 */     sess.save(dc02);
/* 271 */     return aaz308;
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
/*     */   
/*     */   public Long changeSave(RegisterDTO dto) throws AppException {
/* 284 */     HBSession sess = HBUtil.getHBSession();
/* 285 */     List<Dc02> list_dc02 = sess.createQuery("from Dc02 a where a.aac002=:aac002 and a.aae016!='2' order by a.aaz308 desc").setString("aac002", dto.getAac002()).list();
/* 286 */     if (list_dc02.size() > 0)
/*     */     {
/* 288 */       throw new AppException("璇ヤ汉鍛樺凡鐧昏锛?);
/*     */     }
/*     */ 
/*     */     
/* 292 */     Dc02 dc02 = new Dc02();
/* 293 */     Long aaz002 = BusinessLogBS.initializeBusLog("A40013", "1");
/* 294 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "DC02");
/* 295 */     dc02.setAaz308(aaz308);
/* 296 */     CopyIgnoreProperty.copy(dto, dc02);
/* 297 */     dc02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 298 */     SysCal syscal = new SysCal();
/* 299 */     dc02.setAae036(syscal.getSysdate());
/* 300 */     dc02.setAae016("0");
/* 301 */     sess.save(dc02);
/* 302 */     return aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void check(CheckDTO dto) {
/* 313 */     HBSession sess = HBUtil.getHBSession();
/* 314 */     Dc02 dc02 = (Dc02)sess.get(Dc02.class, dto.getAaz308());
/* 315 */     dc02.setAae016(dto.getAae016());
/*     */     try {
/* 317 */       dc02.setAae015((new SysCal()).getSysdate());
/* 318 */     } catch (AppException e) {
/* 319 */       e.printStackTrace();
/*     */     } 
/* 321 */     dc02.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     
/* 323 */     sess.update(dc02);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\resourcesregister\bs\RegisterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
