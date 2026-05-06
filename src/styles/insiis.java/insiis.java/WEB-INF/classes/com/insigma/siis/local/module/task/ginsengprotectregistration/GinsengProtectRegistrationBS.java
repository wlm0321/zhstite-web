/*      */ package WEB.com.insigma.siis.local.module.task.ginsengprotectregistration;
/*      */ 
/*      */ import com.insigma.odin.framework.AppException;
/*      */ import com.insigma.odin.framework.persistence.HBSession;
/*      */ import com.insigma.odin.framework.persistence.HBUtil;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyAlterDTO;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*      */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*      */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*      */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*      */ import com.insigma.siis.local.business.common.entity.Ab01;
/*      */ import com.insigma.siis.local.business.common.entity.Ac01;
/*      */ import com.insigma.siis.local.business.common.entity.Ae02;
/*      */ import com.insigma.siis.local.business.finance.entity.Zw8043;
/*      */ import com.insigma.siis.local.business.finance.entity.ZwD28;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac13;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac14;
/*      */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*      */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*      */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*      */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*      */ import com.insigma.siis.local.module.task.ginsengprotectregistration.GinsengProtectRegistrationForm;
/*      */ import com.insigma.siis.local.util.DateUtil;
/*      */ import com.insigma.siis.local.util.SysCal;
/*      */ import com.lbs.leaf.cp.util.SysUtil;
/*      */ import java.sql.CallableStatement;
/*      */ import java.text.SimpleDateFormat;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Date;
/*      */ import java.util.HashMap;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import java.util.Map;
/*      */ import java.util.Vector;
/*      */ import net.sf.json.JSONArray;
/*      */ import net.sf.json.JSONObject;
/*      */ import org.hibernate.Query;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class GinsengProtectRegistrationBS
/*      */ {
/*      */   public List<ZwD28> projidQuery(String projid) throws AppException {
/*   60 */     List<ZwD28> zdList = new ArrayList<ZwD28>();
/*      */     
/*   62 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/*      */     
/*   64 */     HBSession sess = HBUtil.getHBSession();
/*   65 */     String sql = "select b.ls_ds3,b.ls_ds2,b.aac002,b.aac003,b.aae005,b.aae006,b.bkc124,b.bac132,TO_CHAR(b.bac121/ (1000 * 60 * 60 * 24) + TO_DATE('1970-01-01 08:00:00', 'YYYY/MM/DD HH:MI:SS'), 'YYYY/MM/DD HH24:MI:SS') bac121,TO_CHAR(b.bac122/ (1000 * 60 * 60 * 24) + TO_DATE('1970-01-01 08:00:00', 'YYYY/MM/DD HH:MI:SS'), 'YYYY/MM/DD HH24:MI:SS') bac122,b.aab301,b.bab010,b.bac133,b.bac134,nvl(b.bac161,'1') bac161,b.bae040,b.bae041,b.bae042,b.bke330,b.aac058,b.projid from ZW_8043 a join task.zw_d28 b on a.projid= b.projid where a.mattercode='鍏叡鏈嶅姟-49891-002' and (b.bac161 is null or b.bac161 = '1') and b.bac133 = '1'  and a.bjzt = '0'";
/*      */     
/*   67 */     if ("5".equals(projid)) {
/*   68 */       sql = String.valueOf(sql) + " and b.bac134 = '1'";
/*   69 */     } else if ("6".equals(projid)) {
/*   70 */       sql = String.valueOf(sql) + " and b.bac134 = '2'";
/*      */     } else {
/*   72 */       sql = String.valueOf(sql) + " and b.bac134 = '" + projid + "'";
/*      */     } 
/*      */     
/*   75 */     CommonQueryBS query = new CommonQueryBS();
/*   76 */     query.setConnection(sess.connection());
/*   77 */     query.setQuerySQL(sql);
/*   78 */     Vector<?> vector = query.query();
/*   79 */     Iterator<?> iterator = vector.iterator();
/*   80 */     if (iterator.hasNext()) {
/*   81 */       while (iterator.hasNext()) {
/*      */         
/*   83 */         HashMap map = (HashMap)iterator.next();
/*   84 */         ZwD28 zd28 = new ZwD28();
/*      */         
/*   86 */         if (!"".equals(map.get("aab301")) && map.get("aab301") != null) {
/*   87 */           zd28.setAab301(map.get("aab301").toString());
/*      */         }
/*   89 */         if (!"".equals(map.get("bab010")) && map.get("bab010") != null) {
/*   90 */           zd28.setBab010(map.get("bab010").toString());
/*      */         }
/*   92 */         if (!"".equals(map.get("bac133")) && map.get("bac133") != null) {
/*   93 */           zd28.setBac133(map.get("bac133").toString());
/*      */         }
/*   95 */         if (!"".equals(map.get("bac134")) && map.get("bac134") != null) {
/*   96 */           zd28.setBac134(map.get("bac134").toString());
/*      */         }
/*   98 */         if (!"".equals(map.get("bac161")) && map.get("bac161") != null) {
/*   99 */           zd28.setBac161(map.get("bac161").toString());
/*      */         }
/*  101 */         if (!"".equals(map.get("bae040")) && map.get("bae040") != null) {
/*  102 */           zd28.setBae040(map.get("bae040").toString());
/*      */         }
/*  104 */         if (!"".equals(map.get("bae041")) && map.get("bae041") != null) {
/*  105 */           zd28.setBae041(map.get("bae041").toString());
/*      */         }
/*  107 */         if (!"".equals(map.get("bae042")) && map.get("bae042") != null) {
/*  108 */           zd28.setBae042(map.get("bae042").toString());
/*      */         }
/*  110 */         if (!"".equals(map.get("bke330")) && map.get("bke330") != null) {
/*  111 */           zd28.setBke330(map.get("bke330").toString());
/*      */         }
/*  113 */         if (!"".equals(map.get("aac002")) && map.get("aac002") != null) {
/*  114 */           zd28.setAac002(map.get("aac002").toString());
/*      */         }
/*  116 */         if (!"".equals(map.get("aac003")) && map.get("aac003") != null) {
/*  117 */           zd28.setAac003(map.get("aac003").toString());
/*      */         }
/*  119 */         if (!"".equals(map.get("aac058")) && map.get("aac058") != null) {
/*  120 */           zd28.setAac058(map.get("aac058").toString());
/*      */         }
/*  122 */         if (!"".equals(map.get("aae005")) && map.get("aae005") != null) {
/*  123 */           zd28.setAae005(map.get("aae005").toString());
/*      */         }
/*  125 */         if (!"".equals(map.get("aae006")) && map.get("aae006") != null) {
/*  126 */           zd28.setAae006(map.get("aae006").toString());
/*      */         }
/*  128 */         if (!"".equals(map.get("bkc124")) && map.get("bkc124") != null) {
/*  129 */           zd28.setBkc124(Double.valueOf(Double.parseDouble(map.get("bkc124").toString())));
/*      */         }
/*  131 */         if (!"".equals(map.get("bac132")) && map.get("bac132") != null) {
/*  132 */           zd28.setBac132(map.get("bac132").toString());
/*      */         }
/*      */         try {
/*  135 */           if (!"".equals(map.get("bac121")) && 
/*  136 */             map.get("bac121") != null) {
/*      */             
/*  138 */             String bac121 = sdf.format((new SimpleDateFormat("yyyy/MM/dd HH:mm:ss"))
/*  139 */                 .parse(map.get("bac121").toString()));
/*      */             
/*  141 */             zd28.setBac121(bac121);
/*      */           } 
/*  143 */           if (!"".equals(map.get("bac122")) && 
/*  144 */             map.get("bac122") != null) {
/*      */             
/*  146 */             String bac122 = sdf.format((new SimpleDateFormat("yyyy/MM/dd HH:mm:ss"))
/*  147 */                 .parse(map.get("bac122").toString()));
/*      */             
/*  149 */             zd28.setBac122(bac122);
/*      */           } 
/*  151 */         } catch (Exception e) {
/*  152 */           e.printStackTrace();
/*      */         } 
/*  154 */         if (!"".equals(map.get("projid")) && map.get("projid") != null) {
/*  155 */           zd28.setProjid(map.get("projid").toString());
/*      */         }
/*  157 */         if (!"".equals(map.get("ls_ds2")) && map.get("ls_ds2") != null) {
/*  158 */           zd28.setLs_ds2(map.get("ls_ds2").toString());
/*      */         }
/*  160 */         if (!"".equals(map.get("ls_ds3")) && map.get("ls_ds3") != null) {
/*  161 */           zd28.setLs_ds3(map.get("ls_ds3").toString());
/*      */         }
/*      */         
/*  164 */         Query query2 = sess.createQuery("from Ac01 where aae135 = :aae135");
/*  165 */         query2.setString("aae135", zd28.getAac002());
/*  166 */         List<Ac01> acList1 = query2.list();
/*      */         
/*  168 */         if (!acList1.isEmpty()) {
/*  169 */           zd28.setAac001(((Ac01)acList1.get(0)).getAac001());
/*      */         }
/*  171 */         if ("5".equals(projid)) {
/*  172 */           if (!"".equals(zd28.getLs_ds2()) && zd28.getLs_ds2() != null)
/*  173 */             zdList.add(zd28);  continue;
/*      */         } 
/*  175 */         if ("2".equals(projid)) {
/*      */           
/*  177 */           if ("".equals(zd28.getLs_ds3()) || zd28.getLs_ds3() == null)
/*  178 */             zdList.add(zd28); 
/*      */           continue;
/*      */         } 
/*  181 */         if ("6".equals(projid)) {
/*      */           
/*  183 */           if (!"".equals(zd28.getLs_ds3()) && zd28.getLs_ds3() != null) {
/*  184 */             zdList.add(zd28);
/*      */           }
/*      */           continue;
/*      */         } 
/*  188 */         if ("".equals(zd28.getLs_ds2()) || zd28.getLs_ds2() == null) {
/*  189 */           zdList.add(zd28);
/*      */         }
/*      */       } 
/*      */     }
/*      */ 
/*      */     
/*  195 */     return zdList;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void staffRegister(ZwD28 zwd28) throws AppException {
/*  201 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  203 */     Query query = sess.createQuery("from Ab01 where aab002 = :aab002");
/*  204 */     query.setString("aab002", zwd28.getBab010());
/*  205 */     List<Ab01> tdlist = query.list();
/*      */     
/*  207 */     Ab01 ab01 = new Ab01();
/*  208 */     if (!tdlist.isEmpty()) {
/*  209 */       ab01 = tdlist.get(0);
/*      */     }
/*      */     
/*  212 */     if (ab01.getAaz001() != null && !"".equals(ab01.getAaz001())) {
/*      */       
/*  214 */       List<Ab02> abList = queryAB02List(ab01.getAaz001());
/*      */       
/*  216 */       Query query2 = sess.createQuery("from Ac01 where aae135 = :aae135");
/*  217 */       query2.setString("aae135", zwd28.getAac002());
/*  218 */       List<Ac01> acList1 = query2.list();
/*      */       
/*  220 */       Ac01 ac01 = new Ac01();
/*  221 */       if (!tdlist.isEmpty()) {
/*  222 */         ac01 = acList1.get(0);
/*      */       }
/*      */       
/*  225 */       for (int i = 0; i < abList.size(); i++) {
/*      */         
/*  227 */         Ab02 ab02 = abList.get(i);
/*      */         
/*  229 */         Query query3 = sess.createQuery("from Ac02 where aac001 = :aac001 and aae140 = :aae140");
/*  230 */         query3.setString("aac001", (String)ac01.getAac001());
/*  231 */         query3.setString("aae140", ab02.getAae140());
/*  232 */         List<Ac02> acList2 = query3.list();
/*      */ 
/*      */ 
/*      */         
/*  236 */         if (!acList2.isEmpty()) {
/*      */           
/*  238 */           Ac02 ac02 = acList2.get(0);
/*      */           
/*  240 */           if ("20".equals(ac02.getAae140())) {
/*  241 */             MedicalAccountBS.initMedicalAccount(Long.valueOf(Long.parseLong((new SimpleDateFormat("yyyy")).format(new Date()))), ac02.getAac001(), ac02.getAaz159(), ac02.getAae140());
/*      */           }
/*      */           
/*  244 */           andRenewInsurance(ab01, ab02, ac02, zwd28);
/*      */         }
/*      */         else {
/*      */           
/*  248 */           Ac02 ac02 = saveAc02(ab02, ac01);
/*      */           
/*  250 */           if ("20".equals(ac02.getAae140())) {
/*  251 */             MedicalAccountBS.initMedicalAccount(Long.valueOf(Long.parseLong((new SimpleDateFormat("yyyy")).format(new Date()))), ac02.getAac001(), ac02.getAaz159(), ac02.getAae140());
/*      */           }
/*      */           
/*  254 */           andRenewInsurance(ab01, ab02, ac02, zwd28);
/*      */         } 
/*      */ 
/*      */         
/*  258 */         if (i == abList.size() - 1) {
/*      */           
/*      */           try {
/*      */             
/*  262 */             BusinessLogDTO busLogDTO = new BusinessLogDTO();
/*  263 */             busLogDTO.setAaa121("A20147");
/*  264 */             busLogDTO.setBusType("1");
/*      */             
/*  266 */             if (busLogDTO.getAaa121() == null || busLogDTO.getBusType() == null) {
/*  267 */               throw new AppException("涓氬姟绫诲瀷缂栫爜銆佷笟鍔＄被鍨嬮敊璇?");
/*      */             }
/*  269 */             Ae02 ae02 = new Ae02();
/*  270 */             ae02.setAaa114(busLogDTO.getAaa114());
/*  271 */             ae02.setAae215(busLogDTO.getAae215());
/*      */ 
/*      */             
/*  274 */             Long id = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ002")));
/*  275 */             ae02.setAaz002(id);
/*  276 */             ae02.setAaa121(busLogDTO.getAaa121());
/*  277 */             if (busLogDTO.getAae002() != null) {
/*  278 */               ae02.setAae002(busLogDTO.getAae002());
/*      */             } else {
/*  280 */               ae02.setAae002(getBusinessPeriod(busLogDTO.getBusType()));
/*      */             } 
/*      */             
/*  283 */             ae02.setAae216(DateUtil.sysDateToNum());
/*      */             
/*  285 */             if (busLogDTO.getAae217() == null) {
/*  286 */               busLogDTO.setAae217(HBUtil.getSysdate());
/*      */             }
/*  288 */             ae02.setAae217(busLogDTO.getAae217());
/*      */ 
/*      */             
/*  291 */             ae02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  292 */             ae02.setAae016("0");
/*      */             
/*  294 */             sess.save(ae02);
/*  295 */             sess.flush();
/*      */ 
/*      */             
/*  298 */             CallableStatement proc = sess.connection().prepareCall(
/*  299 */                 "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/*  300 */             proc.setLong(1, ae02.getAaz002().longValue());
/*  301 */             proc.setLong(2, (new SysCal()).getOpym().longValue());
/*  302 */             proc.setString(3, "0");
/*  303 */             proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  304 */             proc.registerOutParameter(5, 4);
/*  305 */             proc.registerOutParameter(6, 12);
/*  306 */             proc.execute();
/*  307 */             int return_ret = proc.getInt(5);
/*  308 */             String return_msg = proc.getString(6);
/*  309 */             proc.close();
/*  310 */             if (return_ret == -1) {
/*  311 */               throw new AppException(return_msg);
/*      */             }
/*  313 */           } catch (Exception e) {
/*  314 */             throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*      */           } 
/*      */         }
/*      */       } 
/*      */     } else {
/*      */       
/*  320 */       throw new AppException("鐧昏澶辫触");
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ab02> queryAB02List(Long aaz001) throws AppException {
/*  328 */     List<Ab02> abList = new ArrayList<Ab02>();
/*      */     
/*  330 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  332 */     String sql = "select * from ab02 where aaz001 = " + aaz001 + " and aae140 in (20,21,22,23,27,40)";
/*  333 */     CommonQueryBS query1 = new CommonQueryBS();
/*  334 */     query1.setConnection(sess.connection());
/*  335 */     query1.setQuerySQL(sql);
/*  336 */     Vector<?> vector = query1.query();
/*  337 */     Iterator<?> iterator = vector.iterator();
/*      */     
/*  339 */     if (iterator.hasNext()) {
/*  340 */       while (iterator.hasNext()) {
/*      */         
/*  342 */         HashMap map = (HashMap)iterator.next();
/*  343 */         Ab02 ab02 = new Ab02();
/*      */         
/*  345 */         if (!"".equals(map.get("aaz040")) && map.get("aaz040") != null) {
/*  346 */           ab02.setAaz040(Long.valueOf(Long.parseLong(map.get("aaz040").toString())));
/*      */         }
/*  348 */         if (!"".equals(map.get("aaz308")) && map.get("aaz308") != null) {
/*  349 */           ab02.setAaz308(Long.valueOf(Long.parseLong(map.get("aaz308").toString())));
/*      */         }
/*  351 */         if (!"".equals(map.get("aaa027")) && map.get("aaa027") != null) {
/*  352 */           ab02.setAaa027(map.get("aaa027").toString());
/*      */         }
/*  354 */         if (!"".equals(map.get("eaz132")) && map.get("eaz132") != null) {
/*  355 */           ab02.setEaz132(map.get("eaz132").toString());
/*      */         }
/*  357 */         if (!"".equals(map.get("aaz001")) && map.get("aaz001") != null) {
/*  358 */           ab02.setAaz001(Long.valueOf(Long.parseLong(map.get("aaz001").toString())));
/*      */         }
/*  360 */         if (!"".equals(map.get("aae140")) && map.get("aae140") != null) {
/*  361 */           ab02.setAae140(map.get("aae140").toString());
/*      */         }
/*  363 */         if (!"".equals(map.get("aab033")) && map.get("aab033") != null) {
/*  364 */           ab02.setAab033(map.get("aab033").toString());
/*      */         }
/*  366 */         if (!"".equals(map.get("aab050")) && map.get("aab050") != null) {
/*  367 */           ab02.setAab050(Long.valueOf(Long.parseLong(map.get("aab050").toString())));
/*      */         }
/*  369 */         if (!"".equals(map.get("aae030")) && map.get("aae030") != null) {
/*  370 */           ab02.setAae030(Long.valueOf(Long.parseLong(map.get("aae030").toString())));
/*      */         }
/*  372 */         if (!"".equals(map.get("aab051")) && map.get("aab051") != null) {
/*  373 */           ab02.setAab051(map.get("aab051").toString());
/*      */         }
/*  375 */         if (!"".equals(map.get("aaz289")) && map.get("aaz289") != null) {
/*  376 */           ab02.setAaz289(Long.valueOf(Long.parseLong(map.get("aaz289").toString())));
/*      */         }
/*  378 */         if (!"".equals(map.get("ezd001")) && map.get("ezd001") != null) {
/*  379 */           ab02.setEzd001(map.get("ezd001").toString());
/*      */         }
/*  381 */         if (!"".equals(map.get("eaa018")) && map.get("eaa018") != null) {
/*  382 */           ab02.setEaa018(map.get("eaa018").toString());
/*      */         }
/*  384 */         if (!"".equals(map.get("eac086")) && map.get("eac086") != null) {
/*  385 */           ab02.setEac086(map.get("eac086").toString());
/*      */         }
/*  387 */         if (!"".equals(map.get("aae011")) && map.get("aae011") != null) {
/*  388 */           ab02.setAae011(map.get("aae011").toString());
/*      */         }
/*  390 */         if (!"".equals(map.get("aae036")) && map.get("aae036") != null) {
/*      */           try {
/*  392 */             ab02.setAae036((new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).parse(map.get("aae036").toString()));
/*  393 */           } catch (Exception e) {
/*  394 */             e.printStackTrace();
/*      */           } 
/*      */         }
/*      */         
/*  398 */         abList.add(ab02);
/*      */       } 
/*      */     }
/*      */     
/*  402 */     return abList;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void andRenewInsurance(Ab01 ab01, Ab02 ab02, Ac02 ac02, ZwD28 zwd28) throws AppException {
/*  408 */     HBSession sess = HBUtil.getHBSession();
/*  409 */     Query query = sess.createQuery("from Ac20 where aaz159 = :aaz159");
/*  410 */     query.setString("aaz159", (String)ac02.getAaz159());
/*  411 */     List<Ac20> tdlist = query.list();
/*      */     
/*  413 */     Ac20 ac20 = getAc20Data(ab01, ab02, ac02, tdlist, zwd28);
/*      */     
/*  415 */     if (!tdlist.isEmpty()) {
/*      */       
/*  417 */       sess.delete(tdlist.get(0));
/*  418 */       sess.save(ac20);
/*  419 */       if ("20".equals(ac02.getAae140())) {
/*  420 */         MedicalAccountBS.initMeAccuInfo(Long.valueOf(Long.parseLong((new SimpleDateFormat("yyyy")).format(new Date()))), ac02.getAac001(), ac02.getAaz159(), ac02.getAae140());
/*      */       }
/*      */     } else {
/*  423 */       sess.save(ac20);
/*  424 */       if ("20".equals(ac02.getAae140())) {
/*  425 */         MedicalAccountBS.initMeAccuInfo(Long.valueOf(Long.parseLong((new SimpleDateFormat("yyyy")).format(new Date()))), ac02.getAac001(), ac02.getAaz159(), ac02.getAae140());
/*      */       }
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Ac02 saveAc02(Ab02 ab02, Ac01 ac01) throws AppException {
/*  434 */     Ac02 ac02 = new Ac02();
/*      */     
/*  436 */     Long currentYearMonthDay = Long.valueOf(Long.parseLong((new SimpleDateFormat("yyyyMMdd")).format(new Date())));
/*      */     
/*  438 */     ac02.setAaz159(Long.valueOf(HBUtil.getSequence("sq_aaz159")));
/*  439 */     ac02.setAaz308(Long.valueOf(HBUtil.getSequence("sq_aaz308")));
/*  440 */     ac02.setEaz132("1");
/*  441 */     ac02.setAaa027(ab02.getAaa027());
/*  442 */     ac02.setAac001(ac01.getAac001());
/*  443 */     ac02.setAae140(ab02.getAae140());
/*  444 */     ac02.setAae030(currentYearMonthDay);
/*  445 */     ac02.setAic001(Long.valueOf(Long.parseLong("0")));
/*  446 */     ac02.setAac033(currentYearMonthDay);
/*  447 */     ac02.setAae206(Long.valueOf(Long.parseLong((new SimpleDateFormat("yyyyMM")).format(new Date()))));
/*  448 */     ac02.setEac070("0");
/*  449 */     ac02.setAac008("1");
/*  450 */     ac02.setAab050(currentYearMonthDay);
/*  451 */     ac02.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  452 */     ac02.setAae036(HBUtil.getSysdate());
/*  453 */     ac02.setEac086("1");
/*  454 */     ac02.setAae002((new SysCal()).getOpym());
/*      */     
/*  456 */     HBSession sess = HBUtil.getHBSession();
/*  457 */     sess.save(ac02);
/*      */     
/*  459 */     return ac02;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Ac20 getAc20Data(Ab01 ab01, Ab02 ab02, Ac02 ac02, List<Ac20> tdlist, ZwD28 zwd28) throws AppException {
/*  465 */     Ac20 ac20 = new Ac20();
/*      */     
/*  467 */     ac20.setAaz157(Long.valueOf(HBUtil.getSequence("sq_aaz157")));
/*  468 */     ac20.setAaz159(ac02.getAaz159());
/*  469 */     ac20.setAaz308(Long.valueOf(HBUtil.getSequence("sq_aaz308")));
/*  470 */     ac20.setEaz132(zwd28.getBac132());
/*  471 */     ac20.setAaa027(ac02.getAaa027());
/*  472 */     ac20.setAaz001(ab01.getAaz001());
/*  473 */     ac20.setAac001(ac02.getAac001());
/*  474 */     ac20.setAae140(ac02.getAae140());
/*  475 */     ac20.setAaz289(ab02.getAaz289());
/*  476 */     ac20.setAab033(ab02.getAab033());
/*  477 */     ac20.setAae030(Long.valueOf(Long.parseLong((new SimpleDateFormat("yyyyMM")).format(new Date()))));
/*  478 */     ac20.setAic020(zwd28.getBkc124());
/*  479 */     ac20.setAac031("1");
/*  480 */     ac20.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  481 */     ac20.setAae036(new Date());
/*  482 */     ac20.setEzd001("00");
/*  483 */     ac20.setAae002((new SysCal()).getOpym());
/*      */ 
/*      */     
/*  486 */     if (!tdlist.isEmpty()) {
/*      */       
/*  488 */       HBSession sess = HBUtil.getHBSession();
/*  489 */       Query query = sess.createQuery("from Ac22 where aaz308 = :aaz308");
/*  490 */       query.setString("aaz308", (String)((Ac20)tdlist.get(0)).getAaz308());
/*  491 */       List<Ac22> aclist = query.list();
/*      */       
/*  493 */       if (!aclist.isEmpty())
/*      */       {
/*  495 */         ac20.setEac066(((Ac22)aclist.get(0)).getEac066());
/*  496 */         ac20.setAac013(((Ac22)aclist.get(0)).getAac013());
/*      */       }
/*      */       else
/*      */       {
/*  500 */         ac20.setEac066("10");
/*  501 */         ac20.setAac013("2");
/*      */       }
/*      */     
/*      */     }
/*      */     else {
/*      */       
/*  507 */       ac20.setEac066("10");
/*  508 */       ac20.setAac013("2");
/*      */     } 
/*      */ 
/*      */     
/*  512 */     return ac20;
/*      */   }
/*      */ 
/*      */   
/*      */   private static Long getBusinessPeriod(String busType) throws AppException {
/*  517 */     SysCal sysCal = new SysCal();
/*  518 */     if (busType.equals("1"))
/*  519 */       return sysCal.getOpym(); 
/*  520 */     if (busType.equals("2"))
/*      */     {
/*  522 */       return sysCal.getPyym();
/*      */     }
/*  524 */     throw new AppException("涓氬姟绫诲瀷閿欒");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void staffRegisterBatch(GinsengProtectRegistrationForm form) throws AppException {
/*  531 */     JSONArray array = JSONArray.fromObject(form.getGrid2Data());
/*  532 */     for (int i = 0; i < array.size(); i++) {
/*  533 */       JSONObject jsonObject = array.getJSONObject(i);
/*  534 */       ZwD28 zwd28 = (ZwD28)JSONObject.toBean(jsonObject, ZwD28.class);
/*  535 */       staffRegister(zwd28);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public List<ZwD28> queryNotChina(String aaz308) throws AppException {
/*  543 */     List<ZwD28> zdList = new ArrayList<ZwD28>();
/*      */     
/*  545 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/*      */     
/*  547 */     HBSession sess = HBUtil.getHBSession();
/*  548 */     String sql = "select b.aaz308,b.bac132,b.aac161,b.aac012_1,b.aac002,b.aac003,b.aae005,b.aae006,b.bkc124_1,b.bac132,TO_CHAR(b.bac121/ (1000 * 60 * 60 * 24) + TO_DATE('1970-01-01 08:00:00', 'YYYY/MM/DD HH:MI:SS'), 'YYYY/MM/DD HH24:MI:SS') bac121,TO_CHAR(b.bac122/ (1000 * 60 * 60 * 24) + TO_DATE('1970-01-01 08:00:00', 'YYYY/MM/DD HH:MI:SS'), 'YYYY/MM/DD HH24:MI:SS') bac122,b.aab301,b.bab010,b.bac133,b.bac134,nvl(b.bac161,'1') bac161,b.bae040,b.bae041,b.bae042,b.bke330,b.aac058,b.projid from ZW_8043 a join task.zw_d28 b on a.projid= b.projid where a.mattercode='鍏叡鏈嶅姟-49891-002' and b.bac161 = '2'  and a.bjzt = '0'";
/*  549 */     CommonQueryBS query = new CommonQueryBS();
/*  550 */     query.setConnection(sess.connection());
/*  551 */     query.setQuerySQL(sql);
/*  552 */     Vector<?> vector = query.query();
/*  553 */     Iterator<?> iterator = vector.iterator();
/*  554 */     if (iterator.hasNext()) {
/*  555 */       while (iterator.hasNext()) {
/*      */         
/*  557 */         HashMap map = (HashMap)iterator.next();
/*  558 */         ZwD28 zd28 = new ZwD28();
/*      */         
/*  560 */         if (!"".equals(map.get("aaz308")) && map.get("aaz308") != null) {
/*  561 */           zd28.setAaz308(Long.valueOf(Long.parseLong(map.get("aaz308").toString())));
/*      */         }
/*  563 */         if (!"".equals(map.get("aab301")) && map.get("aab301") != null) {
/*  564 */           zd28.setAab301(map.get("aab301").toString());
/*      */         }
/*  566 */         if (!"".equals(map.get("bab010")) && map.get("bab010") != null) {
/*  567 */           zd28.setBab010(map.get("bab010").toString());
/*      */         }
/*  569 */         if (!"".equals(map.get("bac133")) && map.get("bac133") != null) {
/*  570 */           zd28.setBac133(map.get("bac133").toString());
/*      */         }
/*  572 */         if (!"".equals(map.get("bac134")) && map.get("bac134") != null) {
/*  573 */           zd28.setBac134(map.get("bac134").toString());
/*      */         }
/*  575 */         if (!"".equals(map.get("bac161")) && map.get("bac161") != null) {
/*  576 */           zd28.setBac161(map.get("bac161").toString());
/*      */         }
/*  578 */         if (!"".equals(map.get("bae040")) && map.get("bae040") != null) {
/*  579 */           zd28.setBae040(map.get("bae040").toString());
/*      */         }
/*  581 */         if (!"".equals(map.get("bae041")) && map.get("bae041") != null) {
/*  582 */           zd28.setBae041(map.get("bae041").toString());
/*      */         }
/*  584 */         if (!"".equals(map.get("bae042")) && map.get("bae042") != null) {
/*  585 */           zd28.setBae042(map.get("bae042").toString());
/*      */         }
/*  587 */         if (!"".equals(map.get("bke330")) && map.get("bke330") != null) {
/*  588 */           zd28.setBke330(map.get("bke330").toString());
/*      */         }
/*  590 */         if (!"".equals(map.get("aac002")) && map.get("aac002") != null) {
/*  591 */           zd28.setAac002(map.get("aac002").toString());
/*      */         }
/*  593 */         if (!"".equals(map.get("aac003")) && map.get("aac003") != null) {
/*  594 */           zd28.setAac003(map.get("aac003").toString());
/*      */         }
/*  596 */         if (!"".equals(map.get("aac058")) && map.get("aac058") != null) {
/*  597 */           zd28.setAac058(map.get("aac058").toString());
/*      */         }
/*  599 */         if (!"".equals(map.get("aae005")) && map.get("aae005") != null) {
/*  600 */           zd28.setAae005(map.get("aae005").toString());
/*      */         }
/*  602 */         if (!"".equals(map.get("aae006")) && map.get("aae006") != null) {
/*  603 */           zd28.setAae006(map.get("aae006").toString());
/*      */         }
/*  605 */         if (!"".equals(map.get("bkc124_1")) && map.get("bkc124_1") != null) {
/*  606 */           zd28.setBkc124(Double.valueOf(Double.parseDouble(map.get("bkc124_1").toString())));
/*      */         }
/*      */         try {
/*  609 */           if (!"".equals(map.get("bac121")) && 
/*  610 */             map.get("bac121") != null) {
/*      */             
/*  612 */             String bac121 = sdf.format((new SimpleDateFormat("yyyy/MM/dd HH:mm:ss"))
/*  613 */                 .parse(map.get("bac121").toString()));
/*      */             
/*  615 */             zd28.setBac121(bac121);
/*      */           } 
/*  617 */           if (!"".equals(map.get("bac122")) && 
/*  618 */             map.get("bac122") != null) {
/*      */             
/*  620 */             String bac122 = sdf.format((new SimpleDateFormat("yyyy/MM/dd HH:mm:ss"))
/*  621 */                 .parse(map.get("bac122").toString()));
/*      */             
/*  623 */             zd28.setBac122(bac122);
/*      */           } 
/*  625 */         } catch (Exception e) {
/*  626 */           e.printStackTrace();
/*      */         } 
/*  628 */         if (!"".equals(map.get("projid")) && map.get("projid") != null) {
/*  629 */           zd28.setProjid(map.get("projid").toString());
/*      */         }
/*  631 */         if (!"".equals(map.get("aac012_1")) && map.get("aac012_1") != null) {
/*  632 */           zd28.setAac012_1(map.get("aac012_1").toString());
/*      */         }
/*  634 */         if (!"".equals(map.get("aac161")) && map.get("aac161") != null) {
/*  635 */           zd28.setAac161(map.get("aac161").toString());
/*      */         }
/*  637 */         if (!"".equals(map.get("bac132")) && map.get("bac132") != null) {
/*      */           
/*  639 */           JSONObject jsonobject = JSONObject.fromObject(map.get("bac132").toString());
/*  640 */           Map<String, String> bac132Map = (Map<String, String>)JSONObject.toBean(jsonobject, HashMap.class);
/*  641 */           zd28.setBac132(bac132Map.get("value"));
/*      */         } 
/*      */         
/*  644 */         Query query2 = sess.createQuery("from Ac01 where aae135 = :aae135");
/*  645 */         query2.setString("aae135", zd28.getAac002());
/*  646 */         List<Ac01> acList1 = query2.list();
/*      */         
/*  648 */         if (!acList1.isEmpty()) {
/*  649 */           zd28.setAac001(((Ac01)acList1.get(0)).getAac001());
/*      */         }
/*      */         
/*  652 */         zdList.add(zd28);
/*      */       } 
/*      */     }
/*  655 */     return zdList;
/*      */   }
/*      */ 
/*      */   
/*      */   public void staffRegisterNotChina(ZwD28 zwd28) throws AppException {
/*  660 */     HBSession sess = HBUtil.getHBSession();
/*  661 */     Query query2 = sess.createQuery("from Ac01 where aae135 = :aae135");
/*  662 */     query2.setString("aae135", zwd28.getAac002());
/*  663 */     List<Ac01> acList1 = query2.list();
/*      */     
/*  665 */     if (acList1.isEmpty()) {
/*  666 */       List<ZwD28> zdList = queryNotChina((String)zwd28.getAaz308());
/*  667 */       ZwD28 zd28 = zdList.get(0);
/*  668 */       saveAc01(zd28);
/*      */     } 
/*      */     
/*  671 */     staffRegister(zwd28);
/*      */   }
/*      */ 
/*      */   
/*      */   public Long saveAc01(ZwD28 zd28) throws AppException {
/*  676 */     HBSession sess = HBUtil.getHBSession();
/*      */     
/*  678 */     Ac01 ac01 = new Ac01();
/*      */     
/*  680 */     ac01.setAac001(Long.valueOf(HBUtil.getSequence("sq_aac001")));
/*  681 */     ac01.setAaz308(Long.valueOf(HBUtil.getSequence("sq_aaz308")));
/*  682 */     PersonPublicBS ppBS = new PersonPublicBS();
/*  683 */     ac01.setEac001(ppBS.createEac001());
/*  684 */     ac01.setAaa029("2");
/*  685 */     ac01.setAae135(zd28.getAac002());
/*  686 */     ac01.setAab301(zd28.getAab301());
/*  687 */     ac01.setAac003(zd28.getAac003());
/*  688 */     ac01.setAac004("9");
/*  689 */     ac01.setAac005("99");
/*  690 */     ac01.setAac006(Long.valueOf(Long.parseLong("19700101")));
/*  691 */     ac01.setAac007(Long.valueOf(Long.parseLong((new SimpleDateFormat("yyyyMMdd")).format(new Date()))));
/*  692 */     ac01.setAac009("40");
/*  693 */     ac01.setAac012(zd28.getAac012_1());
/*  694 */     ac01.setAae005(zd28.getAae005());
/*  695 */     ac01.setAae006(zd28.getAae006());
/*  696 */     ac01.setAae147("5");
/*  697 */     ac01.setEac101(zd28.getAae005());
/*  698 */     ac01.setAac028("1");
/*  699 */     ac01.setEac172(zd28.getAac161());
/*      */     
/*  701 */     sess.save(ac01);
/*      */     
/*  703 */     return ac01.getAac001();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public void staffStopProtect(ZwD28 zwD28) throws AppException {
/*  709 */     HBSession session = HBUtil.getHBSession();
/*      */     
/*  711 */     SysCal syscal = new SysCal();
/*      */     
/*  713 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*      */     
/*  715 */     Query query = session.createQuery("from Ac01 a where a.aae135=:aae135");
/*      */     
/*  717 */     query.setString("aae135", zwD28.getAac002());
/*      */     
/*  719 */     List<Ac01> acList1 = query.list();
/*      */     
/*  721 */     Long aae002 = Long.valueOf(0L);
/*  722 */     Long aaz308 = Long.valueOf(0L);
/*  723 */     Long aaz002 = Long.valueOf(0L);
/*      */     
/*  725 */     if (!acList1.isEmpty()) {
/*      */       
/*  727 */       Ac01 ac01 = acList1.get(0);
/*      */       
/*  729 */       Query query_ac20 = session.createQuery("from Ac20 a where a.aac001=:aac001 and aae140 in (20,21,22,23,27,40)");
/*      */       
/*  731 */       query_ac20.setLong("aac001", ac01.getAac001().longValue());
/*      */       
/*  733 */       List<Ac20> ac20Lst = query_ac20.list();
/*      */       
/*  735 */       if (!ac20Lst.isEmpty()) {
/*      */         
/*  737 */         Ac20 ac20L = ac20Lst.get(0);
/*      */         
/*  739 */         aae002 = ac20L.getAae002();
/*      */         
/*  741 */         for (Ac20 ac20 : ac20Lst) {
/*      */           
/*  743 */           ac20.setAac031("3");
/*      */           
/*  745 */           session.update(ac20);
/*      */         } 
/*      */       } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*      */       try {
/*  755 */         BusinessLogDTO busLogDTO = new BusinessLogDTO();
/*      */         
/*  757 */         busLogDTO.setAaa121("A20148");
/*      */         
/*  759 */         busLogDTO.setBusType("1");
/*      */         
/*  761 */         if (busLogDTO.getAaa121() == null || busLogDTO.getBusType() == null)
/*      */         {
/*  763 */           throw new AppException("涓氬姟绫诲瀷缂栫爜銆佷笟鍔＄被鍨嬮敊璇?");
/*      */         }
/*      */ 
/*      */         
/*  767 */         Ae02 ae02 = new Ae02();
/*      */ 
/*      */ 
/*      */         
/*  771 */         Long id = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ002")));
/*      */         
/*  773 */         ae02.setAaz002(id);
/*      */         
/*  775 */         ae02.setAaa121(busLogDTO.getAaa121());
/*      */         
/*  777 */         if (busLogDTO.getAae002() != null) {
/*      */           
/*  779 */           ae02.setAae002(busLogDTO.getAae002());
/*      */         }
/*      */         else {
/*      */           
/*  783 */           ae02.setAae002(getBusinessPeriod(busLogDTO.getBusType()));
/*      */         } 
/*      */ 
/*      */         
/*  787 */         ae02.setAae216(DateUtil.sysDateToNum());
/*      */ 
/*      */ 
/*      */         
/*  791 */         if (busLogDTO.getAae217() == null)
/*      */         {
/*  793 */           busLogDTO.setAae217(HBUtil.getSysdate());
/*      */         }
/*      */ 
/*      */         
/*  797 */         ae02.setAae217(busLogDTO.getAae217());
/*      */ 
/*      */ 
/*      */         
/*  801 */         ae02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*      */         
/*  803 */         ae02.setAae016("0");
/*      */         
/*  805 */         aaz002 = ae02.getAaz002();
/*      */ 
/*      */ 
/*      */         
/*  809 */         session.save(ae02);
/*      */         
/*  811 */         session.flush();
/*      */         
/*  813 */         BusinessEventDTO eventDto = new BusinessEventDTO();
/*      */         
/*  815 */         eventDto.setAaz002(ae02.getAaz002());
/*      */         
/*  817 */         eventDto.setAaz309("AC13");
/*      */         
/*  819 */         List<Ac02> ab02List = queryAb02List(ac01.getAac001());
/*      */         
/*  821 */         ShuXingAlterBS ppbs = new ShuXingAlterBS();
/*      */         
/*  823 */         UnitsPublicBS upbs = new UnitsPublicBS();
/*      */         
/*  825 */         Long aaz001 = queryAaz001(zwD28.getBab010());
/*  826 */         for (Ac02 ac02 : ab02List) {
/*      */           
/*  828 */           Long begintime = getBegintime();
/*  829 */           List<Ac43> ac43Lst = upbs.checkac43two(ac01.getAac001(), begintime, syscal.getOpym(), ac02.getAae140(), aaz001);
/*      */           
/*  831 */           if (ac43Lst != null && !ac43Lst.isEmpty()) {
/*      */             
/*  833 */             PropertyAlterDTO propertydto = ppbs.getPersonInfotoo(ac01.getAac001(), aaz001);
/*      */             
/*  835 */             Ac13 ac13 = new Ac13();
/*      */             
/*  837 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*      */             
/*  839 */             ac13.setAab033("2");
/*      */             
/*  841 */             ac13.setAaz308(aaz308);
/*      */             
/*  843 */             ac13.setEaa035("2");
/*      */             
/*  845 */             ac13.setEaz040("鑱屽伐鍋滀繚閫€璐癸紒");
/*      */             
/*  847 */             ac13.setEaz133("2");
/*      */ 
/*      */ 
/*      */             
/*  851 */             session.save(ac13);
/*      */             
/*  853 */             for (int i = 0; i < ac43Lst.size(); i++) {
/*      */               
/*  855 */               Ac14 ac14 = new Ac14();
/*      */               
/*  857 */               ac14.setAaz223(((Ac43)ac43Lst.get(i)).getAaz223());
/*      */               
/*  859 */               ac14.setAaz308(ac13.getAaz308());
/*      */               
/*  861 */               ac14.setEaz039(Long.valueOf(HBUtil.getSequence("SQ_EAZ039")));
/*      */               
/*  863 */               session.save(ac14);
/*      */             } 
/*      */           } 
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  872 */         CallableStatement proc = session.connection().prepareCall(
/*      */             
/*  874 */             "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/*      */         
/*  876 */         proc.setLong(1, ae02.getAaz002().longValue());
/*      */         
/*  878 */         proc.setLong(2, (new SysCal()).getOpym().longValue());
/*      */         
/*  880 */         proc.setString(3, "0");
/*      */         
/*  882 */         proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*      */         
/*  884 */         proc.registerOutParameter(5, 4);
/*      */         
/*  886 */         proc.registerOutParameter(6, 12);
/*      */         
/*  888 */         proc.execute();
/*      */         
/*  890 */         int return_ret = proc.getInt(5);
/*      */         
/*  892 */         String return_msg = proc.getString(6);
/*      */         
/*  894 */         proc.close();
/*      */         
/*  896 */         if (return_ret == -1)
/*      */         {
/*  898 */           throw new AppException(return_msg);
/*      */         
/*      */         }
/*      */       }
/*  902 */       catch (Exception e) {
/*      */         
/*  904 */         throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*      */       } 
/*      */       
/*  907 */       session.flush();
/*      */       
/*  909 */       String aaa121 = "A20147";
/*      */       
/*  911 */       aae002 = syscal.getOpym();
/*      */ 
/*      */       
/*      */       try {
/*  915 */         CallableStatement proc = session.connection().prepareCall(
/*      */             
/*  917 */             "{call SBP_FUNDCOLLECT.p_Backfee(?,?,?,?,?,?)}");
/*      */         
/*  919 */         proc.setLong(1, aaz308.longValue());
/*      */         
/*  921 */         proc.setLong(2, aae002.longValue());
/*      */         
/*  923 */         proc.setString(3, aaa121);
/*      */         
/*  925 */         proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*      */         
/*  927 */         proc.registerOutParameter(5, 4);
/*      */         
/*  929 */         proc.registerOutParameter(6, 12);
/*      */         
/*  931 */         proc.execute();
/*      */         
/*  933 */         int return_ret = proc.getInt(5);
/*      */         
/*  935 */         String return_msg = proc.getString(6);
/*      */         
/*  937 */         proc.close();
/*      */         
/*  939 */         if (return_ret == -1)
/*      */         {
/*  941 */           throw new AppException(return_msg);
/*      */         
/*      */         }
/*      */       }
/*  945 */       catch (Exception e) {
/*      */         
/*  947 */         throw new AppException("璋冪敤鍩洪噾閫€杩樺瓨鍌ㄨ繃绋嬪紓甯?, e);
/*      */       } 
/*      */ 
/*      */       
/*  951 */       Date aae035 = DateUtil.compactStringToDate(String.valueOf(syscal.getOpym() + "01"));
/*      */       
/*  953 */       ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/*  954 */       Long aac001 = ((Ac01)acList1.get(0)).getAac001();
/*  955 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/*      */       
/*      */       try {
/*  958 */         MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "2", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), "0", aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/*  959 */       } catch (Exception e) {
/*  960 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊锛屼汉鍛業D锛? + String.valueOf(aac001), e);
/*      */       } 
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<Ac02> queryAb02List(Long aac001) {
/*  968 */     HBSession session = HBUtil.getHBSession();
/*  969 */     Query query = session.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140 in (20,21,22,23,40)");
/*  970 */     query.setLong("aac001", aac001.longValue());
/*  971 */     List<Ac02> acList1 = query.list();
/*      */     
/*  973 */     return acList1;
/*      */   }
/*      */   
/*      */   public List<Ac43> queryAc43List(Long aac001, Long aaz001) throws AppException {
/*  977 */     HBSession session = HBUtil.getHBSession();
/*  978 */     Query query = session.createQuery("from Ac43  a where a.aaz001=:aaz001 and a.aac001=:aac001");
/*  979 */     query.setLong("aac001", aac001.longValue());
/*  980 */     query.setLong("aaz001", aaz001.longValue());
/*  981 */     List<Ac43> ac43Lst = query.list();
/*  982 */     if (ac43Lst == null || ac43Lst.isEmpty()) {
/*  983 */       return null;
/*      */     }
/*  985 */     return ac43Lst;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Long queryAaz001(String bab010) {
/*  991 */     HBSession session = HBUtil.getHBSession();
/*  992 */     Query query = session.createQuery("from Ab01 t where t.aab002 = :aab002");
/*  993 */     query.setString("aab002", bab010);
/*  994 */     List<Ab01> ab01Lst = query.list();
/*  995 */     if (ab01Lst == null || ab01Lst.isEmpty()) {
/*  996 */       return null;
/*      */     }
/*  998 */     return ((Ab01)ab01Lst.get(0)).getAaz001();
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Long getBegintime() throws AppException {
/* 1004 */     SysCal syscal = new SysCal();
/*      */     
/* 1006 */     Long begintime = Long.valueOf(0L);
/*      */     
/* 1008 */     Long time = Long.valueOf(syscal.getOpym().substring(4));
/*      */     
/* 1010 */     if (time.longValue() != 1L) {
/*      */       
/* 1012 */       begintime = Long.valueOf(syscal.getOpym().longValue() - 1L);
/*      */     }
/*      */     else {
/*      */       
/* 1016 */       begintime = Long.valueOf(String.valueOf(syscal.getOpym().longValue() / 100L - 1L) + '\f');
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/* 1021 */     return begintime;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public ZwD28 staffStopProtectBatch(GinsengProtectRegistrationForm form) throws AppException {
/* 1027 */     ZwD28 zwd28 = new ZwD28();
/* 1028 */     JSONArray array = JSONArray.fromObject(form.getGrid2Data());
/* 1029 */     for (int i = 0; i < array.size(); i++) {
/* 1030 */       JSONObject jsonObject = array.getJSONObject(i);
/* 1031 */       zwd28 = (ZwD28)JSONObject.toBean(jsonObject, ZwD28.class);
/* 1032 */       staffStopProtect(zwd28);
/*      */     } 
/* 1034 */     return zwd28;
/*      */   }
/*      */ 
/*      */   
/*      */   public void save8008(ZwD28 zwd28) throws AppException {
/* 1039 */     HBSession sess = HBUtil.getHBSession();
/*      */ 
/*      */     
/* 1042 */     Query query4 = sess.createQuery("from Zw8043 where projid = :projid");
/* 1043 */     query4.setString("projid", zwd28.getProjid());
/* 1044 */     List<Zw8043> zwList = query4.list();
/*      */     
/* 1046 */     if (!zwList.isEmpty()) {
/* 1047 */       Zw8043 zw8043 = zwList.get(0);
/* 1048 */       zw8043.setBjzt("2");
/* 1049 */       sess.save(zw8043);
/*      */     } else {
/* 1051 */       throw new AppException("缁熶竴鍔炰欢缂栫爜涓嶈兘涓虹┖");
/*      */     } 
/*      */ 
/*      */     
/*      */     try {
/* 1056 */       CallableStatement proc = sess.connection().prepareCall(
/* 1057 */           "{call task.pkg_callback_zw20.pro_bjzw8006(?,?,?,?)}");
/* 1058 */       proc.setString(1, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1059 */       proc.setString(2, zwd28.getProjid());
/* 1060 */       proc.registerOutParameter(3, 4);
/* 1061 */       proc.registerOutParameter(4, 12);
/* 1062 */       proc.execute();
/* 1063 */       int return_ret = proc.getInt(3);
/* 1064 */       String return_msg = proc.getString(4);
/* 1065 */       proc.close();
/* 1066 */       if (return_ret == -1) {
/* 1067 */         throw new AppException(return_msg);
/*      */       }
/* 1069 */     } catch (Exception e) {
/* 1070 */       throw new AppException("璋冪敤淇濆瓨鍙楃悊閫氳繃淇℃伅瀛樺偍杩囩▼寮傚父", e);
/*      */     } 
/*      */     
/*      */     try {
/* 1074 */       sess.flush();
/*      */ 
/*      */       
/* 1077 */       CallableStatement proc = sess.connection().prepareCall(
/* 1078 */           "{call task.pkg_callback_zw20.Pro_Bjzw8008(?,?,?,?,?)}");
/* 1079 */       proc.setString(1, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 1080 */       proc.setString(2, zwd28.getProjid());
/* 1081 */       proc.setString(3, zwd28.getBjjg());
/* 1082 */       proc.registerOutParameter(4, 4);
/* 1083 */       proc.registerOutParameter(5, 12);
/* 1084 */       proc.execute();
/* 1085 */       int return_ret = proc.getInt(4);
/* 1086 */       String return_msg = proc.getString(5);
/* 1087 */       proc.close();
/* 1088 */       if (return_ret == -1) {
/* 1089 */         throw new AppException(return_msg);
/*      */       }
/* 1091 */     } catch (Exception e) {
/* 1092 */       throw new AppException("璋冪敤淇濆瓨鍔炵粨閫氳繃淇℃伅瀛樺偍杩囩▼寮傚父", e);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public List<ZwD28> queryFlexible(String projid) throws AppException {
/* 1099 */     List<ZwD28> zdList = new ArrayList<ZwD28>();
/*      */     
/* 1101 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/*      */     
/* 1103 */     HBSession sess = HBUtil.getHBSession();
/* 1104 */     String sql = "select b.ls_ds3,b.ls_ds2,b.aac002,b.aac003,b.aae005,b.aae006,b.bkc124,b.bac132,TO_CHAR(b.bac121/ (1000 * 60 * 60 * 24) + TO_DATE('1970-01-01 08:00:00', 'YYYY/MM/DD HH:MI:SS'), 'YYYY/MM/DD HH24:MI:SS') bac121,TO_CHAR(b.bac122/ (1000 * 60 * 60 * 24) + TO_DATE('1970-01-01 08:00:00', 'YYYY/MM/DD HH:MI:SS'), 'YYYY/MM/DD HH24:MI:SS') bac122,b.aab301,b.bab010,b.bac133,b.bac134,nvl(b.bac161,'1') bac161,b.bae040,b.bae041,b.bae042,b.bke330,b.aac058,b.projid from ZW_8043 a join task.zw_d28 b on a.projid= b.projid where a.mattercode='鍏叡鏈嶅姟-49891-002' and b.bac133 = '2' and a.bjzt = '0'";
/*      */     
/* 1106 */     if ("1".equals(projid)) {
/* 1107 */       sql = String.valueOf(sql) + " and b.bac134 = '1'";
/*      */     }
/*      */     
/* 1110 */     CommonQueryBS query = new CommonQueryBS();
/* 1111 */     query.setConnection(sess.connection());
/* 1112 */     query.setQuerySQL(sql);
/* 1113 */     Vector<?> vector = query.query();
/* 1114 */     Iterator<?> iterator = vector.iterator();
/* 1115 */     if (iterator.hasNext()) {
/* 1116 */       while (iterator.hasNext()) {
/*      */         
/* 1118 */         HashMap map = (HashMap)iterator.next();
/* 1119 */         ZwD28 zd28 = new ZwD28();
/*      */         
/* 1121 */         if (!"".equals(map.get("aab301")) && map.get("aab301") != null) {
/* 1122 */           zd28.setAab301(map.get("aab301").toString());
/*      */         }
/* 1124 */         if (!"".equals(map.get("bab010")) && map.get("bab010") != null) {
/* 1125 */           zd28.setBab010(map.get("bab010").toString());
/*      */         }
/* 1127 */         if (!"".equals(map.get("bac133")) && map.get("bac133") != null) {
/* 1128 */           zd28.setBac133(map.get("bac133").toString());
/*      */         }
/* 1130 */         if (!"".equals(map.get("bac134")) && map.get("bac134") != null) {
/* 1131 */           zd28.setBac134(map.get("bac134").toString());
/*      */         }
/* 1133 */         if (!"".equals(map.get("bac161")) && map.get("bac161") != null) {
/* 1134 */           zd28.setBac161(map.get("bac161").toString());
/*      */         }
/* 1136 */         if (!"".equals(map.get("bae040")) && map.get("bae040") != null) {
/* 1137 */           zd28.setBae040(map.get("bae040").toString());
/*      */         }
/* 1139 */         if (!"".equals(map.get("bae041")) && map.get("bae041") != null) {
/* 1140 */           zd28.setBae041(map.get("bae041").toString());
/*      */         }
/* 1142 */         if (!"".equals(map.get("bae042")) && map.get("bae042") != null) {
/* 1143 */           zd28.setBae042(map.get("bae042").toString());
/*      */         }
/* 1145 */         if (!"".equals(map.get("bke330")) && map.get("bke330") != null) {
/* 1146 */           zd28.setBke330(map.get("bke330").toString());
/*      */         }
/* 1148 */         if (!"".equals(map.get("aac002")) && map.get("aac002") != null) {
/* 1149 */           zd28.setAac002(map.get("aac002").toString());
/*      */         }
/* 1151 */         if (!"".equals(map.get("aac003")) && map.get("aac003") != null) {
/* 1152 */           zd28.setAac003(map.get("aac003").toString());
/*      */         }
/* 1154 */         if (!"".equals(map.get("aac058")) && map.get("aac058") != null) {
/* 1155 */           zd28.setAac058(map.get("aac058").toString());
/*      */         }
/* 1157 */         if (!"".equals(map.get("aae005")) && map.get("aae005") != null) {
/* 1158 */           zd28.setAae005(map.get("aae005").toString());
/*      */         }
/* 1160 */         if (!"".equals(map.get("aae006")) && map.get("aae006") != null) {
/* 1161 */           zd28.setAae006(map.get("aae006").toString());
/*      */         }
/* 1163 */         if (!"".equals(map.get("bkc124")) && map.get("bkc124") != null) {
/* 1164 */           zd28.setBkc124(Double.valueOf(Double.parseDouble(map.get("bkc124").toString())));
/*      */         }
/* 1166 */         if (!"".equals(map.get("bac132")) && map.get("bac132") != null) {
/* 1167 */           zd28.setBac132(map.get("bac132").toString());
/*      */         }
/*      */         try {
/* 1170 */           if (!"".equals(map.get("bac121")) && 
/* 1171 */             map.get("bac121") != null) {
/*      */             
/* 1173 */             String bac121 = sdf.format((new SimpleDateFormat("yyyy/MM/dd HH:mm:ss"))
/* 1174 */                 .parse(map.get("bac121").toString()));
/*      */             
/* 1176 */             zd28.setBac121(bac121);
/*      */           } 
/* 1178 */           if (!"".equals(map.get("bac122")) && 
/* 1179 */             map.get("bac122") != null) {
/*      */             
/* 1181 */             String bac122 = sdf.format((new SimpleDateFormat("yyyy/MM/dd HH:mm:ss"))
/* 1182 */                 .parse(map.get("bac122").toString()));
/*      */             
/* 1184 */             zd28.setBac122(bac122);
/*      */           } 
/* 1186 */         } catch (Exception e) {
/* 1187 */           e.printStackTrace();
/*      */         } 
/* 1189 */         if (!"".equals(map.get("projid")) && map.get("projid") != null) {
/* 1190 */           zd28.setProjid(map.get("projid").toString());
/*      */         }
/* 1192 */         if (!"".equals(map.get("ls_ds2")) && map.get("ls_ds2") != null) {
/* 1193 */           zd28.setLs_ds2(map.get("ls_ds2").toString());
/*      */         }
/* 1195 */         if (!"".equals(map.get("ls_ds3")) && map.get("ls_ds3") != null) {
/* 1196 */           zd28.setLs_ds3(map.get("ls_ds3").toString());
/*      */         }
/*      */         
/* 1199 */         Query query2 = sess.createQuery("from Ac01 where aae135 = :aae135");
/* 1200 */         query2.setString("aae135", zd28.getAac002());
/* 1201 */         List<Ac01> acList1 = query2.list();
/*      */         
/* 1203 */         if (!acList1.isEmpty()) {
/* 1204 */           zd28.setAac001(((Ac01)acList1.get(0)).getAac001());
/*      */         }
/* 1206 */         zdList.add(zd28);
/*      */       } 
/*      */     }
/* 1209 */     return zdList;
/*      */   }
/*      */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\task\ginsengprotectregistration\GinsengProtectRegistrationBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
