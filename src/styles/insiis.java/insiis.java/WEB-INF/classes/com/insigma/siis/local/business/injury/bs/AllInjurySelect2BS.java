/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.module.injurymgmt.allselect2.Allselect2Dto;
/*     */ import com.insigma.siis.local.module.injurymgmt.allselect2.InjuryInfo;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AllInjurySelect2BS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(Allselect2Dto dto) throws AppException {
/*  26 */     HBSession sess = HBUtil.getHBSession();
/*  27 */     if (dto.getBilltype().equals("1")) {
/*  28 */       for (int i = 0; i < dto.getLists().size(); i++) {
/*  29 */         String sql = "select a.aac001 aac001,a.aaz002 aaz002 from Lc18 a where not exists (select 1 from operationaudit m,printlog n,aa50 o where m.opseno=n.opseno and m.seno=o.aaz002 and o.aaz308=a.aaz308 and n.repid='JX01021029') and a.aac001=" + dto.getAac001() + " and a.aaz002=" + ((InjuryInfo)dto.getLists().get(i)).getAaz002();
/*  30 */         CommonQueryBS query = new CommonQueryBS();
/*  31 */         query.setConnection(sess.connection());
/*  32 */         query.setQuerySQL(sql);
/*  33 */         Vector<?> vector = query.query();
/*  34 */         Iterator<?> iterator = vector.iterator();
/*  35 */         if (iterator.hasNext()) {
/*  36 */           HashMap tmp = (HashMap)iterator.next();
/*  37 */           if (tmp.get("aaz002") != null) {
/*  38 */             throw new AppException("璇ヤ汉鍛樺凡缁忔墦鍗拌繃浜? + tmp.get("aaz002"));
/*     */           }
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/*  44 */     Connection connection = null;
/*  45 */     PreparedStatement statementinsert = null;
/*  46 */     String insertSql = "insert into Lc18 (aac001,aaa121,aae002,aaz002,ycxscbzj,szf,dsfzf,elc072,ycxgwbzj,elc014,eac050,elc007,elc004,elc005,alc178,ycxylbz,elc075,aae013,aaz308,aaz127) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
/*  47 */     CommonQueryBS common = new CommonQueryBS();
/*     */     try {
/*  49 */       connection = sess.connection();
/*  50 */       connection.setAutoCommit(false);
/*  51 */       statementinsert = common.getPreparedStatement(connection, insertSql);
/*  52 */       for (int i = 0; i < dto.getLists().size(); i++) {
/*  53 */         InjuryInfo info = new InjuryInfo();
/*  54 */         CopyIgnoreProperty.copy(dto.getLists().get(i), info);
/*  55 */         statementinsert.setObject(1, dto.getAac001());
/*  56 */         statementinsert.setObject(2, info.getAaa121());
/*  57 */         statementinsert.setObject(3, info.getAae002());
/*  58 */         statementinsert.setObject(4, info.getAaz002());
/*  59 */         statementinsert.setObject(5, info.getYcxscbzj());
/*  60 */         statementinsert.setObject(6, info.getSzf());
/*  61 */         statementinsert.setObject(7, info.getDsfzf());
/*  62 */         statementinsert.setObject(8, info.getElc072());
/*  63 */         statementinsert.setObject(9, info.getYcxgwbzj());
/*  64 */         statementinsert.setObject(10, info.getElc014());
/*  65 */         statementinsert.setObject(11, info.getEac050());
/*  66 */         statementinsert.setObject(12, info.getElc007());
/*  67 */         statementinsert.setObject(13, info.getElc004());
/*  68 */         statementinsert.setObject(14, info.getElc005());
/*  69 */         statementinsert.setObject(15, info.getAlc178());
/*  70 */         statementinsert.setObject(16, info.getYcxylbz());
/*  71 */         statementinsert.setObject(17, info.getElc075());
/*  72 */         statementinsert.setObject(18, info.getAae013());
/*     */         
/*  74 */         Long aaz308 = null;
/*     */         try {
/*  76 */           aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "LC18");
/*  77 */         } catch (Exception exception) {}
/*     */ 
/*     */         
/*  80 */         statementinsert.setObject(19, aaz308);
/*  81 */         statementinsert.setObject(20, dto.getAaz127());
/*     */         
/*  83 */         statementinsert.addBatch();
/*     */       } 
/*  85 */       sess.flush();
/*  86 */       statementinsert.executeBatch();
/*  87 */     } catch (SQLException e) {
/*  88 */       common.isColse();
/*  89 */       throw new AppException("", e);
/*     */     } finally {
/*  91 */       common.isColse();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String checkBill(Long aaz002) throws AppException {
/*     */     String billType;
/*     */     try {
/*  99 */       CallableStatement proc = HBUtil.getHBSession().connection().prepareCall(
/* 100 */           "{call sbp_benefitpaybala.checkinjurebill(?,?,?,?)}");
/* 101 */       proc.setLong(1, aaz002.longValue());
/* 102 */       proc.registerOutParameter(2, 12);
/* 103 */       proc.registerOutParameter(3, 4);
/* 104 */       proc.registerOutParameter(4, 12);
/* 105 */       proc.execute();
/* 106 */       billType = proc.getString(2);
/* 107 */       int return_ret = proc.getInt(3);
/* 108 */       String return_msg = proc.getString(4);
/* 109 */       proc.close();
/* 110 */       if (return_ret == -1) {
/* 111 */         throw new AppException(return_msg);
/*     */       }
/* 113 */     } catch (Exception e) {
/* 114 */       throw new AppException("璋冪敤宸ヤ激鍗曟嵁鎵撳嵃鍒ゆ柇寮傚父", e);
/*     */     } 
/* 116 */     return billType;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {}
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\AllInjurySelect2BS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
