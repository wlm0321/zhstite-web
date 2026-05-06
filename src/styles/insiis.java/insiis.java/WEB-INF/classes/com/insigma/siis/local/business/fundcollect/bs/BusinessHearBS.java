/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.businesshear.BusinessHearDto;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.sql.Connection;
/*    */ import java.sql.PreparedStatement;
/*    */ import java.sql.SQLException;
/*    */ import java.util.HashMap;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BusinessHearBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(BusinessHearDto dto) throws AppException {
/* 28 */     HBSession session = HBUtil.getHBSession();
/* 29 */     Long aaz308 = null;
/*    */     try {
/* 31 */       aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "EC01");
/* 32 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 35 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 36 */     Connection connection = null;
/* 37 */     PreparedStatement statementinsert = null;
/* 38 */     String insertSql = "insert into Ec01 (aaz308,aac001,aaz001,slywxm,tjcl,aae005,aae011,aae005_2,aae036,sldh,aae005_3,aae013) values (?,?,?,?,?,?,?,?,?,?,?,?)";
/* 39 */     CommonQueryBS common = new CommonQueryBS();
/*    */     
/*    */     try {
/* 42 */       connection = session.connection();
/* 43 */       connection.setAutoCommit(false);
/* 44 */       statementinsert = common.getPreparedStatement(connection, insertSql);
/*    */       
/* 46 */       statementinsert.setLong(1, aaz308.longValue());
/* 47 */       statementinsert.setLong(2, dto.getAac001().longValue());
/* 48 */       statementinsert.setLong(3, dto.getAaz001().longValue());
/* 49 */       statementinsert.setString(4, dto.getSlywxm());
/* 50 */       statementinsert.setString(5, dto.getTjcl());
/* 51 */       statementinsert.setString(6, dto.getAae005());
/* 52 */       statementinsert.setString(7, aae011);
/* 53 */       statementinsert.setString(8, dto.getAae005_2());
/* 54 */       SysCal syscal = new SysCal();
/* 55 */       statementinsert.setDate(9, DateUtil.getSqlDate(syscal.getSysdate()));
/*    */       
/* 57 */       Long sldh = null;
/* 58 */       String sql3 = "select max(to_number(trim(sldh))) sldh from Ec01";
/* 59 */       List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql3);
/* 60 */       if (hpLst.size() > 0) {
/* 61 */         HashMap hp = hpLst.get(0);
/* 62 */         if (hp.get("sldh") != null) {
/* 63 */           sldh = Long.valueOf(Long.valueOf(hp.get("sldh").toString()).longValue() + 1L);
/*    */         } else {
/* 65 */           sldh = Long.valueOf(201400001L);
/*    */         } 
/*    */       } else {
/* 68 */         sldh = Long.valueOf(201400001L);
/*    */       } 
/* 70 */       statementinsert.setString(10, sldh.toString());
/* 71 */       statementinsert.setString(11, dto.getAae0053());
/* 72 */       statementinsert.setString(12, dto.getBz());
/*    */       
/* 74 */       statementinsert.addBatch();
/* 75 */       session.flush();
/* 76 */       statementinsert.executeBatch();
/* 77 */     } catch (SQLException e) {
/* 78 */       common.isColse();
/* 79 */       throw new AppException("", e);
/*    */     } finally {
/* 81 */       common.isColse();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\BusinessHearBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
