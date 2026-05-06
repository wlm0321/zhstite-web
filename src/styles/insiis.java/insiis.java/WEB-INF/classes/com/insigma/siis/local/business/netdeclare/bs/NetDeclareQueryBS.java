/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetDeclareDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class NetDeclareQueryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public PageQueryData getNetDeclareVerifyInfo(SearchDTO searchDTO, String aaa121, String aae002beg, String aae002end, String orgInfo, String aac003, String aae135) throws AppException {
/*  39 */     String sql = "select /*+rule*/t.cae001,decode(t.cae002,'43','A40003','44','A40003','49','A40003','45','A40004','47','A40005','48','A40006','50','A40007','51','A40008','52','A40009') aaa121,to_number(to_char(t.cae005,'yyyymm')) aae284,t.cae007 aae011,t.cae007 aae014,t.cae005 aae217,t.cae008 aae218,0 aaz002, nvl(t.aac001,(select aac001 from ac01 where aae135=b.aac157 and rownum=1)) aac001,(select b.eab001 from ab01 b where b.aaz001=t.cae003) as eab001,nvl((select d.aac003 from ac01 d where d.aac001=t.aac001),b.aac003) as aac003,(select e.aae044 from ae10 e where e.aaz001=t.cae003) as aae044  from net_ae01 t,net_ac21 b where t.cae004='1' and t.cae006='41' and t.cae002 <>'46' and t.cae001=b.cae001(+) ";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  45 */     if (aaa121 != null && !"".equalsIgnoreCase(aaa121)) {
/*  46 */       if ("A40003".equalsIgnoreCase(aaa121)) {
/*  47 */         sql = String.valueOf(sql) + " and  t.cae002 in ('43','44','49') ";
/*     */       }
/*  49 */       if ("A40004".equalsIgnoreCase(aaa121)) {
/*  50 */         sql = String.valueOf(sql) + " and  t.cae002 ='45' ";
/*     */       }
/*  52 */       if ("A40005".equalsIgnoreCase(aaa121)) {
/*  53 */         sql = String.valueOf(sql) + " and  t.cae002 ='47' ";
/*     */       }
/*  55 */       if ("A40006".equalsIgnoreCase(aaa121)) {
/*  56 */         sql = String.valueOf(sql) + " and  t.cae002 ='48' ";
/*     */       }
/*  58 */       if ("A40007".equalsIgnoreCase(aaa121)) {
/*  59 */         sql = String.valueOf(sql) + " and  t.cae002 ='50' ";
/*     */       }
/*  61 */       if ("A40008".equalsIgnoreCase(aaa121)) {
/*  62 */         sql = String.valueOf(sql) + " and  t.cae002 ='51' ";
/*     */       }
/*  64 */       if ("A40009".equalsIgnoreCase(aaa121)) {
/*  65 */         sql = String.valueOf(sql) + " and  t.cae002 ='52' ";
/*     */       }
/*     */     } 
/*  68 */     if (aae002beg != null && !aae002beg.equalsIgnoreCase("")) {
/*  69 */       sql = String.valueOf(sql) + " and t.cae005 >= to_date('" + aae002beg + "','yyyymmdd') ";
/*     */     }
/*  71 */     if (aae002end != null && !aae002end.equalsIgnoreCase("")) {
/*  72 */       sql = String.valueOf(sql) + " and t.cae005 <= to_date('" + aae002end + "','yyyymmdd')+1 ";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  77 */     if (aac003 != null && !"".equalsIgnoreCase(aac003)) {
/*  78 */       sql = String.valueOf(sql) + " and  t.aac001 in (select c.aac001 from ac01 c where c.aac003 like  '%" + aac003 + "%')";
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  83 */     if (aae135 != null && !"".equalsIgnoreCase(aae135)) {
/*  84 */       sql = String.valueOf(sql) + " and  t.aac001 in (select c.aac001 from ac01 c where c.aae135 like  '%" + aae135 + "%')";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  92 */     if (orgInfo != null && !"".equalsIgnoreCase(orgInfo)) {
/*  93 */       sql = String.valueOf(sql) + " and  t.cae003 =(select aaz001 from ab01 where eab001='" + orgInfo + "') ";
/*     */     }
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
/* 128 */     sql = String.valueOf(sql) + " order by t.cae008 desc";
/* 129 */     CommQueryBS bs = new CommQueryBS();
/* 130 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public NetDeclareDTO getNetDeclareVerifyAuditPerson() throws AppException {
/* 140 */     HBSession sess = HBUtil.getHBSession();
/* 141 */     CommonQueryBS query = new CommonQueryBS();
/* 142 */     query.setConnection(sess.connection());
/* 143 */     String sql = "select a1.userid as aae011,a1.operatorname as aae011name,(select a2.userid from (select distinct u.userid,u.operatorname from sysuser u where u.userid in (select b.aae014 from  ae02 b where b.aaa121 in ('A40001','A40002','A40003','A40004','A40005','A40006'))) a2) as aae014,(select a2.operatorname from (select distinct u.userid,u.operatorname from sysuser u where u.userid in (select b.aae014 from  ae02 b where b.aaa121 in ('A40001','A40002','A40003','A40004','A40005','A40006'))) a2) as aae014name from (select distinct s.userid,s.operatorname from sysuser s where s.userid in (select a.aae011 from  ae02 a where a.aaa121 in ('A40001','A40002','A40003','A40004','A40005','A40006'))) a1  ";
/*     */ 
/*     */ 
/*     */     
/* 147 */     query.setQuerySQL(sql);
/* 148 */     Vector<?> vector = query.query();
/* 149 */     Iterator<?> iterator = vector.iterator();
/* 150 */     List<KeyAndValueDTO> lst1 = new ArrayList<KeyAndValueDTO>();
/* 151 */     List<KeyAndValueDTO> lst2 = new ArrayList<KeyAndValueDTO>();
/* 152 */     NetDeclareDTO dto = new NetDeclareDTO();
/* 153 */     while (iterator.hasNext()) {
/*     */       
/* 155 */       HashMap tmp = (HashMap)iterator.next();
/* 156 */       dto.getClass(); NetDeclareDTO.Net_Query netQuery = new NetDeclareDTO.Net_Query(dto);
/* 157 */       CopyIgnoreProperty.copyHashMap(tmp, netQuery);
/* 158 */       KeyAndValueDTO keyDto1 = new KeyAndValueDTO();
/* 159 */       KeyAndValueDTO keyDto2 = new KeyAndValueDTO();
/* 160 */       keyDto1.setKey(netQuery.getAae011());
/* 161 */       keyDto1.setValue(netQuery.getAae011name());
/* 162 */       keyDto2.setKey(netQuery.getAae014());
/* 163 */       keyDto2.setValue(netQuery.getAae014name());
/* 164 */       lst1.add(keyDto1);
/* 165 */       lst2.add(keyDto2);
/*     */     } 
/* 167 */     dto.setLst1(lst1);
/* 168 */     dto.setLst2(lst2);
/* 169 */     return dto;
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
/*     */   public PageQueryData getOrgTerminateInfo(SearchDTO searchDTO, String jsrq, String aae036, String flag) throws AppException {
/* 182 */     int i = 0;
/* 183 */     String sql = "select id,sbbm,qymc,jjxz,zt,jsrq,flag,aae036 from db02 ";
/* 184 */     if (jsrq != null && !"".equals(jsrq)) {
/* 185 */       sql = String.valueOf(sql) + " where jsrq >to_date('" + jsrq + " 00:00:00','yyyy-mm-dd hh24:mi:ss') and jsrq < to_date('" + jsrq + " 00:00:00','yyyy-mm-dd hh24:mi:ss')+1 ";
/* 186 */       i = 1;
/*     */     } 
/* 188 */     if (aae036 != null && !"".equals(aae036)) {
/* 189 */       if (i == 0) {
/* 190 */         sql = String.valueOf(sql) + " where aae036 >to_date('" + aae036 + " 00:00:00','yyyy-mm-dd hh24:mi:ss') and aae036 < to_date('" + aae036 + " 00:00:00','yyyy-mm-dd hh24:mi:ss')+1 ";
/* 191 */         i = 1;
/*     */       } else {
/* 193 */         sql = String.valueOf(sql) + " and aae036 >to_date('" + aae036 + " 00:00:00','yyyy-mm-dd hh24:mi:ss') and aae036 < to_date('" + aae036 + " 00:00:00','yyyy-mm-dd hh24:mi:ss')+1 ";
/*     */       } 
/*     */     }
/*     */     
/* 197 */     if (flag != null && !"".equalsIgnoreCase(flag)) {
/* 198 */       if (i == 0) {
/* 199 */         sql = String.valueOf(sql) + " where flag=" + flag;
/*     */       } else {
/* 201 */         sql = String.valueOf(sql) + " and flag=" + flag;
/*     */       } 
/*     */     }
/* 204 */     sql = String.valueOf(sql) + " order by id desc";
/* 205 */     CommQueryBS bs = new CommQueryBS();
/* 206 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private boolean containsChinese(String str) {
/* 217 */     for (int i = 0; i < str.length(); i++) {
/*     */       
/* 219 */       if (str.substring(i, i + 1).matches("[\\u4e00-\\u9fa5]+"))
/* 220 */         return true; 
/*     */     } 
/* 222 */     return false;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetDeclareQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
