<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<table width="98%" >
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:textIconEdit property="AKB020" label="医疗机构" required="true" disabled="false" />
			     <td>
			        <table>
			           <tr>			       
			              <odin:textEdit property="AAE002B" label="结算年月段" size="10" required="true"/>
			              <td nowrap>---</td>
			              <odin:textEdit property="AAE002E" size="10"/>
			           </tr>			
			        </table>
			     </td>
			     <td  align="left"><odin:button text="查询" handler ="doSave" /></td>
			   </tr>			   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>

		<odin:gridWithPagingTool autoFill="false" url="/samples/tag/pageJsonData.jsp" property="grid5" pageSize="15" title="结算信息" width="775" height="200">
		<odin:gridJsonDataModel  id="id" root="data" totalProperty="totalCount">
		  <odin:gridDataCol name="AAE030" />
		  <odin:gridDataCol name="AAE031" />
		  <odin:gridDataCol name="EKA034" />
		  <odin:gridDataCol name="AKA060" />
		  <odin:gridDataCol name="AKA061" />
		  <odin:gridDataCol name="AKA069" />
		  <odin:gridDataCol name="AKA063" />
		  <odin:gridDataCol name="AKA101" />
		  <odin:gridDataCol name="aka067" type="float"/>
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="EKA025" type="float"/>
		  <odin:gridDataCol name="EKA026"/>
		  <odin:gridDataCol name="eka040" type="float"/>
		  <odin:gridDataCol name="EKE002"/>
		  <odin:gridDataCol name="EKE003" />		
		  <odin:gridDataCol name="ead026" isLast="true" type="float"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  id="yes" header="社保编号" dataIndex="AAE030" width="60"/>
		  <odin:gridColumn  header="姓名" dataIndex="AAE031" width="60"/>
		  <odin:gridColumn  header="性别" dataIndex="EKA034" width="60"/>
		  <odin:gridColumn  header="人员性质" dataIndex="AKA060" width="60"/>
		  <odin:gridColumn  header="单位名称" dataIndex="AKA061" width="60"/>
		  <odin:gridColumn  header="入院日期" dataIndex="AKA069" width="60"/>
		  <odin:gridColumn  header="出院日期" dataIndex="AKA063" width="60"/>
		  <odin:gridColumn  header="住院天数" dataIndex="AKA101" width="60"/>
		  <odin:gridColumn  header="总费用" dataIndex="aka067" width="60"/>
		  <odin:gridColumn  header="乙类自负" dataIndex="aka068" width="60"/>
		  <odin:gridColumn  header="自费费用" dataIndex="EKA025" width="60"/>
		  <odin:gridColumn  header="统筹支付" dataIndex="EKA026" width="60"/>
		  <odin:gridColumn  header="超定额费用" dataIndex="eka040" width="60"/>
		  <odin:gridColumn  header="住院诊断" dataIndex="EKE002" width="60"/>
		  <odin:gridColumn  header="超定额类别" dataIndex="EKE003" width="60"/>
		  <odin:gridColumn  header="扣款金额" dataIndex="ead026" width="60" isLast="true" />
		</odin:gridColumnModel>				
		</odin:gridWithPagingTool>

		<odin:tab id="tab" width="98%" height="300">
   <odin:tabModel>
       <odin:tabItem title="药品费用明细" id="tab1"></odin:tabItem>
       <odin:tabItem title="诊疗费用明细" id="tab2" isLast="true"></odin:tabItem>
   </odin:tabModel>
   
   <odin:tabCont itemIndex="tab1">
     <table><tr><td valign="top"><div id="gridDiv_grid1"></div></td></tr></table>
   </odin:tabCont>
   
   <odin:tabCont itemIndex="tab2">
     <table><tr><td valign="top"><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont>   
</odin:tab>
 
 		<odin:gridSelectColJs name="KCYY" selectData=""></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="KCLB" selectData=""></odin:gridSelectColJs>
		<odin:editgrid property="gritd2" autoFill="false" width="768" height="160" applyTo="gridDiv_grid1">
		<odin:gridDataModel>
		  <odin:gridDataCol name="EKD007" />
		  <odin:gridDataCol name="EKA034" />
		  <odin:gridDataCol name="AKA061" />   
		  <odin:gridDataCol name="AKA074"/>
		  <odin:gridDataCol name="AKA067" />
		  <odin:gridDataCol name="AKC225" type="float"/>
		  <odin:gridDataCol name="AKC226" type="float" />
		  <odin:gridDataCol name="AKC227" type="float" />
		  <odin:gridDataCol name="AKA069" type="float" />
		  <odin:gridDataCol name="EKC109" type="float" />
		  <odin:gridDataCol name="AKC228" type="float" />
		  <odin:gridDataCol name="EKC058" type="float" />
		  <odin:gridDataCol name="EKC126" type="float" />
		   <odin:gridDataCol name="KCYY" />
		  <odin:gridDataCol name="KCLB"  isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  id="yfes" header="明细序号"  dataIndex="EKD007" width="60"/>
		  <odin:gridColumn  header="项目编码" dataIndex="EKA034" width="60"/>
		  <odin:gridColumn  header="项目名称" dataIndex="AKA061" width="60"/>
		  <odin:gridColumn  header="单位" dataIndex="AKA067" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="AKC225" width="40"/>
		  <odin:gridEditColumn  header="数量"  dataIndex="AKC226" editor="number" width="40"/>
		  <odin:gridColumn  header="金额"  dataIndex="AKC227" width="40"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="AKA069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="EKC109" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="AKC228" width="60"/>
		  <odin:gridEditColumn  header="扣除数量"  dataIndex="EKC058" editor="number" width="60"/>
		  <odin:gridEditColumn  header="扣除金额"  dataIndex="EKC126" editor="number" width="60" />
		  <odin:gridEditColumn  header="扣除原因"  dataIndex="KCYY" editor="select" width="60" />
		  <odin:gridEditColumn  header="扣除类别"  dataIndex="KCLB" editor="select" width="60" isLast="true"/>
		</odin:gridColumnModel>
		<odin:griddata>
		        ['1',,,,,,,,,,,,,,]
		</odin:griddata>		
		</odin:editgrid>

		<odin:gridSelectColJs name="KCYY" selectData=""></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="KCLB" selectData=""></odin:gridSelectColJs>
		<odin:editgrid property="gri6d8"  width="767" height="160" applyTo="gridDiv_grid2">
		  <odin:gridDataModel>
		  <odin:gridDataCol name="EKD007" />
		  <odin:gridDataCol name="EKA034" />
		  <odin:gridDataCol name="AKA061" />   
		  <odin:gridDataCol name="AKA067" />
		  <odin:gridDataCol name="AKC225" type="float"/>
		  <odin:gridDataCol name="AKC226" type="float" />
		  <odin:gridDataCol name="AKC227" type="float" />
		  <odin:gridDataCol name="AKA069" type="float" />
		  <odin:gridDataCol name="EKC109" type="float" />
		  <odin:gridDataCol name="AKC228" type="float" />
		  <odin:gridDataCol name="EKC058" type="float" />
		  <odin:gridDataCol name="EKC126" type="float" />
		  <odin:gridDataCol name="KCLB" />
		  <odin:gridDataCol name="KCYY"  isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  id="yesg2" header="明细序号"  dataIndex="EKD007" width="60"/>
		  <odin:gridColumn  header="项目编号" dataIndex="EKA034" width="60"/>
		  <odin:gridColumn  header="项目名称" dataIndex="AKA061" width="60"/>
		  <odin:gridColumn  header="单位" dataIndex="AKA067" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="AKC225" width="40"/>
		  <odin:gridEditColumn  header="数量"  dataIndex="AKC226" editor="number" width="40"/>
		  <odin:gridColumn  header="金额"  dataIndex="AKC227" width="40"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="AKA069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="EKC109" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="AKC228" width="60"/>
		  <odin:gridEditColumn  header="扣除数量"  dataIndex="EKC058" editor="number" width="60"/>
		  <odin:gridEditColumn  header="扣除金额"  dataIndex="EKC126" editor="number" width="60" />
		  <odin:gridEditColumn  header="扣除原因"  dataIndex="KCYY" editor="select" width="60" />
		  <odin:gridEditColumn  header="扣除类别"  dataIndex="KCLB" editor="select" width="60" isLast="true"/> 
		</odin:gridColumnModel>
		<odin:griddata>
		        ['1',,,,,,,,,,,,,]
		</odin:griddata>		
		</odin:editgrid>

<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="100%"><iframe width="100%" height="25" src="<%=ctxpath%>/pages/medicalmgmt/expertdeduct/ExpertDeduct_button.jsp"></iframe></td>
   </tr>
</table> 

</odin:base>
</body>
</html>

