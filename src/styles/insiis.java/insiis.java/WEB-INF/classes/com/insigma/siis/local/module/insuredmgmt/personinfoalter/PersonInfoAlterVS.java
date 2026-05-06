/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.personinfoalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.SysfunctionManager;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.entity.SbdsUserlog;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sysmanager.comm.entity.Sysfunction;
/*     */ import com.insigma.siis.local.business.QMCBLX.bs.QmcbInfoBackDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoAlterDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoAlterEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*     */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.Qmcb.LxInfoSelect.GG02VS;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PersonInfoAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public PersonInfoAlterDTO getPersonJbInfo(Long aac001) throws AppException {
/*  39 */     PersonInfoAlterEventBS bs = new PersonInfoAlterEventBS();
/*  40 */     return bs.getPersonInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkIdCard(String idCard) throws AppException {
/*  49 */     IdCardManageBS bs = new IdCardManageBS();
/*  50 */     return bs.checkIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean checkIdCardRepeated(String idCard) throws AppException {
/*  61 */     PersonPublicBS bs = new PersonPublicBS();
/*  62 */     return bs.checkIdCardRepeated(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public char getSex(String idCard) throws AppException {
/*  72 */     IdCardManageBS bs = new IdCardManageBS();
/*  73 */     return bs.getSexFromIdCard(idCard);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getBirthday(String idCard) throws AppException {
/*  83 */     IdCardManageBS bs = new IdCardManageBS();
/*  84 */     return bs.getBirthdayFromIdCard(idCard);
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(PersonInfoAlterDTO dto) throws Exception {
/* 101 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*     */     
/* 103 */     logDto.setAaa121("A20010");
/*     */     try {
/* 105 */       this.aaz002 = BusinessLogBS.initializeBusLog("A20010", "1");
/* 106 */     } catch (Exception e) {
/* 107 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*     */     
/* 110 */     PersonInfoAlterEventBS bs = new PersonInfoAlterEventBS();
/* 111 */     dto.setAaz002(this.aaz002);
/* 112 */     bs.setPersonInfoAlterDTO(dto);
/* 113 */     bs.save(dto);
/*     */ 
/*     */     
/* 116 */     YgDTO dto1 = new YgDTO();
/* 117 */     dto1.setAaa121("A2101");
/* 118 */     dto1.setAac001(dto.getAac001().toString());
/* 119 */     dto1.setFunctionid("A2101");
/* 120 */     dto1.setSyncStatus("I");
/* 121 */     dto1.setSystemid("003");
/* 122 */     dto1.setFromdata("0");
/* 123 */     dto1.setEae024("0");
/* 124 */     YgBS ygbs = new YgBS();
/* 125 */     ygbs.shenbao(dto1);
/*     */ 
/*     */     
/* 128 */     Thread.sleep(1000L);
/*     */ 
/*     */     
/* 131 */     YgDTO dto2 = new YgDTO();
/* 132 */     dto2.setAaa121("A2102");
/* 133 */     dto2.setAac001(dto.getAac001().toString());
/* 134 */     dto2.setFunctionid("A2102");
/* 135 */     dto2.setSyncStatus("I");
/* 136 */     dto2.setSystemid("003");
/* 137 */     dto2.setFromdata("0");
/* 138 */     dto2.setEae024("0");
/* 139 */     YgBS ygbs2 = new YgBS();
/* 140 */     ygbs2.shouli(dto2);
/*     */ 
/*     */ 
/*     */     
/* 144 */     AuditManager.addAudit(this.aaz002);
/*     */     
/* 146 */     Sysfunction sysfun = SysfunctionManager.getModuleSysfunction();
/* 147 */     if (!sysfun.getAuflag().equals("1") && dto.getAuflag().equals("1")) {
/* 148 */       AuditManager.audit(sysfun.getFunctionid(), new Long(OpLogManager.getOpseno()));
/*     */     }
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 162 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 185 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 186 */     QmcbService qs = new QmcbService();
/* 187 */     Long opseno = Long.valueOf(OpLogManager.getOpseno());
/*     */     
/* 189 */     HBSession sess1 = HBUtil.getHBSession();
/* 190 */     List<SbdsUserlog> lin = sess1.createQuery("from SbdsUserlog where opseno=" + OpLogManager.getOpseno()).list();
/* 191 */     if (lin.size() > 0) {
/* 192 */       String aac001 = ((SbdsUserlog)lin.get(0)).getAac001();
/*     */ 
/*     */       
/* 195 */       YgDTO dto1 = new YgDTO();
/* 196 */       dto1.setAaa121("A2103");
/* 197 */       dto1.setAac001(aac001.toString());
/* 198 */       dto1.setFunctionid("A2103");
/* 199 */       dto1.setSyncStatus("I");
/* 200 */       dto1.setSystemid("003");
/* 201 */       dto1.setFromdata("0");
/* 202 */       dto1.setEae024("0");
/* 203 */       YgBS ygbs = new YgBS();
/*     */       try {
/* 205 */         ygbs.banli(dto1);
/* 206 */       } catch (Exception e) {
/*     */         
/* 208 */         e.printStackTrace();
/*     */       } 
/*     */       
/*     */       try {
/* 212 */         Thread.sleep(2000L);
/* 213 */       } catch (InterruptedException e1) {
/*     */         
/* 215 */         e1.printStackTrace();
/*     */       } 
/*     */ 
/*     */       
/* 219 */       YgDTO dto2 = new YgDTO();
/* 220 */       dto2.setAaa121("A2104");
/* 221 */       dto2.setAac001(aac001.toString());
/* 222 */       dto2.setFunctionid("A2104");
/* 223 */       dto2.setSyncStatus("I");
/* 224 */       dto2.setSystemid("003");
/* 225 */       dto2.setFromdata("0");
/* 226 */       dto2.setEae024("0");
/* 227 */       YgBS ygbs2 = new YgBS();
/*     */       try {
/* 229 */         ygbs2.banjie(dto2);
/* 230 */       } catch (Exception e) {
/*     */         
/* 232 */         e.printStackTrace();
/*     */       } 
/*     */       
/*     */       try {
/* 236 */         Thread.sleep(2000L);
/* 237 */       } catch (InterruptedException e1) {
/*     */         
/* 239 */         e1.printStackTrace();
/*     */       } 
/*     */ 
/*     */       
/* 243 */       YgDTO dto3 = new YgDTO();
/* 244 */       dto3.setAaa121("A2105");
/* 245 */       dto3.setAac001(aac001.toString());
/* 246 */       dto3.setFunctionid("A2105");
/* 247 */       dto3.setSyncStatus("I");
/* 248 */       dto3.setSystemid("003");
/* 249 */       dto3.setFromdata("0");
/* 250 */       dto3.setEae024("0");
/* 251 */       YgBS ygbs3 = new YgBS();
/*     */       try {
/* 253 */         ygbs3.songda(dto3);
/* 254 */       } catch (Exception e) {
/*     */         
/* 256 */         e.printStackTrace();
/*     */       } 
/*     */     } else {
/* 259 */       throw new AppException("鎿嶄綔鏃ュ織ID瀵瑰簲鐨勪汉鍛業D涓嶅瓨鍦?");
/*     */     } 
/*     */     
/* 262 */     QmcbInfoBackDTO dto = qs.qmcb_send1(opseno);
/* 263 */     GG02VS gg = new GG02VS();
/* 264 */     if (dto.getRet().equals("3")) {
/* 265 */       HBSession sess = HBUtil.getHBSession();
/* 266 */       List<SbdsUserlog> li = sess.createQuery("from SbdsUserlog where opseno=" + OpLogManager.getOpseno()).list();
/* 267 */       if (li.size() > 0)
/* 268 */       { String aac001 = ((SbdsUserlog)li.get(0)).getAac001();
/*     */ 
/*     */         
/* 271 */         qs.Qmcb_6020(aac001, Long.valueOf(0L));
/* 272 */         qs.Qmcb_6030(aac001, Long.valueOf(0L));
/* 273 */         List<String> li2 = sess.createSQLQuery("select aae135 from ac01 where aac001=" + aac001).list();
/* 274 */         if (li2.size() > 0)
/* 275 */         { qs.qmcb_6331_code(null, null, null, li2.get(0));
/* 276 */           List<String> li1 = sess.createSQLQuery("select aae140 from qmcb_cx_bc22  where aac002 ='" + (String)li2.get(0) + "'").list();
/* 277 */           for (String o : li1) {
/* 278 */             if (o.equals("110"))
/* 279 */               qs.Qmcb_6031_yl(aac001, Long.valueOf(0L)); 
/* 280 */             if (o.equals("170"))
/* 281 */               qs.Qmcb_6031_jb(aac001, Long.valueOf(0L)); 
/* 282 */             if (o.equals("410"))
/* 283 */               qs.Qmcb_6031_gs(aac001, Long.valueOf(0L)); 
/* 284 */             if (o.equals("390"))
/* 285 */               qs.Qmcb_6031_yb(aac001, Long.valueOf(0L)); 
/* 286 */             if (o.equals("210"))
/* 287 */               qs.Qmcb_6031_sy(aac001, Long.valueOf(0L)); 
/*     */           }  }
/* 289 */         else { throw new AppException("鏃ュ織缂栧彿鏈夎"); }  }
/* 290 */       else { throw new AppException("鏃ュ織閿欒"); }
/*     */     
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\personinfoalter\PersonInfoAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
