/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.OrgRetireInfoQueryDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ 
/*    */ public class OrgRetireInfoQueryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<OrgRetireInfoQueryDTO> loadBasicMessage(Long aaz001, String eae003) throws AppException {
/* 23 */     List<OrgRetireInfoQueryDTO> list = new ArrayList<OrgRetireInfoQueryDTO>();
/* 24 */     SysCal sysCal = new SysCal();
/* 25 */     int temp_date = DateUtil.addMonths(sysCal.getPjym().intValue(), 1);
/*    */     
/* 27 */     HBSession sess = HBUtil.getHBSession();
/* 28 */     CommonQueryBS query = new CommonQueryBS();
/* 29 */     query.setConnection(sess.connection());
/* 30 */     StringBuffer sql = new StringBuffer("select ac01.eac001,ac01.aac003,ac01.aae135,ac01.aac004,decode(ac01.aac006,0,'',decode(sign(ac01.aac006-20100101),1,'',to_char(to_date(ac01.aac006,'yyyyMMdd'),'yyyy-MM'))) aac006,decode(nvl(ac01.aac007,''),'','',to_char(to_date(ac01.aac007,'yyyyMMdd'),'yyyy-MM-dd')) aac007,ic10.aic161,to_char(ic10.aic162,'yyyy-MM') aic162,to_char(to_date(ac60.eae007,'yyyyMM'),'yyyy-MM') eae007,ac60.aae116,ac61.txgz from Ac01 ac01,Ac60 ac60,Ic10 ic10,(select c.aac001,c.eae003,sum(a.aae019) txgz from Ac61 a,aa17 b,ac60 c where a.aaa036=b.aaa036 and a.aac001=c.aac001 and c.eae003='" + 
/*    */ 
/*    */ 
/*    */ 
/*    */         
/* 35 */         eae003 + "' and b.eae003=c.eae003 and c.eae003 in ('10','11','16','13') and c.aae116='0' and c.aaz001=" + aaz001 + " and " + temp_date + ">=a.aae041 and (" + temp_date + "<=a.aae042 or a.aae042 is null) group by c.aac001,c.eae003) ac61 " + 
/* 36 */         "where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001 and ac60.eae003 in ('10','11','16','13') and ac60.aae116='0' and ac60.eae003=ic10.aae140 and ac60.aac001=ac61.aac001(+) and ac60.eae003=ac61.eae003(+) " + 
/* 37 */         "and ac60.eae003='" + eae003 + "' and ac60.aaz001=" + aaz001 + " order by ac01.eac001");
/*    */     
/* 39 */     query.setQuerySQL(sql.toString());
/* 40 */     Vector<?> vector = query.query();
/* 41 */     Iterator<?> iterator = vector.iterator();
/* 42 */     while (iterator.hasNext()) {
/* 43 */       OrgRetireInfoQueryDTO dto = new OrgRetireInfoQueryDTO();
/* 44 */       HashMap tmp = (HashMap)iterator.next();
/* 45 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 46 */       list.add(dto);
/*    */     } 
/*    */     
/* 49 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\OrgRetireInfoQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
