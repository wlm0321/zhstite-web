<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>购买商业保险审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 

<script type="text/javascript" src="ComInsVerify.js"></script>
<script type="text/javascript" src="queryExpMasterStub.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window> 
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/commercialinsuranceverify/SaveAction.do?method=save" method="post">
<odin:hidden   property="eae020"/>
<odin:hidden   property="aaz216"/>
<odin:hidden   property="aaz218"/>
<odin:hidden   property="aaz217"/>
<odin:hidden   property="flag"/>
<odin:hidden   property="eaz003"/>
<!--<odin:hidden   property="eaz004_str"/>-->
<!--<odin:hidden   property="eaz004_end"/>-->
 

<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		   <tr>   
			 <tags:BasicPeopleInfoSimple />
			 <odin:textEdit property="aac003" label="姓名" /> 
			 <odin:textEdit property="aae135" label="身份证" />
			 <odin:hidden property="akc021"/>
			 
			 <odin:hidden property="biaoji"/>
		   </tr> 
		   <tr>	
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="ake010_str" label="结算时间段" size="9" onchange="startDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="ake010_end" size="9" onchange="endDate(this)" />
					</tr>		
				</table>
			</td>	     		
		    <odin:select property="aae016" codeType="aae016" label="审核状态" width="145"/>
		   </tr>
		    <tr>	
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="aae015_str" label="审核时间段" size="9" onchange="startDate2(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="aae015_end" size="9" onchange="endDate2(this)" />
					</tr>
				</table>
			</td>
			<td align="center" colspan="2"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		   </tr>
		</table>
	</odin:groupBox>
   </td>
</tr>
</table>

<odin:gridSelectColJs name="aaa170" codeType="AAA170" />
<odin:gridSelectColJs name="aae128" codeType="AAE128" />
<odin:gridSelectColJs name="aae129" codeType="AAE129" />
<odin:gridSelectColJs name="aae145" codeType="AAE145" />
<odin:gridSelectColJs name="aae008" codeType="AAE008" />
<odin:gridSelectColJs name="eaz050" codeType="EAZ050" />
<odin:gridSelectColJs name="aae011" codeType="AAE011" />
<odin:gridSelectColJs name="aae014" codeType="AAE011" />
<odin:editgrid property="grid1" width="768" height="360" topBarId="myToolBar" autoFill="false" title="购买商业保险费用信息"  rowDbClick="getOpsenoInfo">
  <odin:gridJsonDataModel>
  	<odin:gridDataCol name="check"/>
  	<odin:gridDataCol name="aaz227"/>
  	<odin:gridDataCol name="opseno"/>
	<odin:gridDataCol name="aaz226"/>
	<odin:gridDataCol name="aae140"/>
	<odin:gridDataCol name="eae020"/>
	<odin:gridDataCol name="aac003"/>
	<odin:gridDataCol name="eac001"/>
	<odin:gridDataCol name="aae145"/>
	<odin:gridDataCol name="aae008"/>
	<odin:gridDataCol name="aae009"/>
	<odin:gridDataCol name="aae010"/>
	<odin:gridDataCol name="eaz050"/>
	<odin:gridDataCol name="aac003s"/>
	<odin:gridDataCol name="aae135s"/>
	<odin:gridDataCol name="aaa170"/>
	<odin:gridDataCol name="aae128"/>
    <odin:gridDataCol name="aae129"/>
    <odin:gridDataCol name="ake007"/>
	<odin:gridDataCol name="aae019"/>
	<odin:gridDataCol name="ake024"/>
	<odin:gridDataCol name="eke054"/>
	<odin:gridDataCol name="eke100"/>
	<odin:gridDataCol name="aka151"/>
    <odin:gridDataCol name="akb081"/>
    <odin:gridDataCol name="ake036"/>
    <odin:gridDataCol name="elc007"/>
	<odin:gridDataCol name="akb067"/>
	<odin:gridDataCol name="xgxx" />
	<odin:gridDataCol name="aae011"/>
	<odin:gridDataCol name="aae014"/>
	<odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  	<odin:gridColumn header="选择" width="50"   header="selectall"  gridName="grid1"  dataIndex="check"  editor="checkbox" edited="true"/>
  	<odin:gridColumn header="基础信息ID"  dataIndex="aaz227" hidden="true"/>
  	<odin:gridColumn hidden="true" header="日志ID" dataIndex="opseno"/>
  	<odin:gridColumn header="结算ID"  dataIndex="aaz226" hidden="true"/>
  	<odin:gridColumn header="险种类型"   dataIndex="aae140" hidden="true"/>
  	<odin:gridColumn header="医保小险种" dataIndex="eae020" hidden="true"/>
  	<odin:gridColumn header="姓名" dataIndex="aac003" width="60"/>
  	<odin:gridColumn header="社保编号"  dataIndex="eac001" width="80"/>
  	<odin:gridColumn header="支付方式" dataIndex="aae145"  width="80" codeType="AAE145" editor="select" edited="false"/>
  	<odin:gridColumn header="银行" dataIndex="aae008" width="80" codeType="AAE008" editor="select" edited="false"/>
	<odin:gridColumn header="银行账户名称" dataIndex="aae009" width="80" />
	<odin:gridColumn header="银行账户" dataIndex="aae010" width="140" />
	<odin:gridColumn header="银行账户类型" dataIndex="eaz050" width="80" codeType="EAZ050" editor="select" edited="false"/>
  	<odin:gridColumn header="购买人"  width="60" dataIndex="aac003s"/>
  	<odin:gridColumn header="购买人身份证号" width="120" dataIndex="aae135s"/>
  	<odin:gridColumn header="购买人与支出人关系"  width="80" dataIndex="aaa170" codeType="AAA170" editor="select"/>
  	<odin:gridColumn header="保险公司"  width="120" dataIndex="aae128" codeType="AAE128" editor="select"/>
  	<odin:gridColumn header="保险产品"  width="120" dataIndex="aae129" codeType="AAE129" editor="select"/>
  	<odin:gridColumn header="购买日期"  width="80" dataIndex="ake007" />
  	<odin:gridColumn header="购买金额"  width="60" dataIndex="aae019" />
 	<odin:gridColumn header="保险单号"  width="60" dataIndex="ake024"/>
 	<odin:gridColumn header="购买年度"   dataIndex="eke054" hidden="true"/>
 	<odin:gridColumn header="银行账户ID" dataIndex="eke100" hidden="true"/>
 	<odin:gridColumn header="起付标准" dataIndex="aka151" width="80"/>
 	<odin:gridColumn header="可报费用" dataIndex="akb081" hidden="true"/>
 	<odin:gridColumn header="历年账户支出" dataIndex="ake036" width="80"/>
 	<odin:gridColumn header="合计报销金额" dataIndex="elc007" hidden="true"/>
 	<odin:gridColumn header="个人现金支付" dataIndex="akb067" width="80"/>
 	<odin:gridColumn header="经办人" dataIndex="aae011" editor="select" edited="false" width="80" />
	<odin:gridColumn header="审核人" dataIndex="aae014" editor="select" edited="false" width="80" />
  	<odin:gridColumn header="备注"  width="60" dataIndex="aae013" isLast="true"/>
	</odin:gridColumnModel>
<odin:gridJsonData>
		{
       	data:[]
   	}				
</odin:gridJsonData>		
</odin:editgrid>

		
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button property="shtg" text="审核通过" handler ="save" /></td>   
    <td width="40"><odin:button property="shbtg" text="审核不通过" handler ="update" /></td> 
   </tr>
</table> 
</odin:form>
<script>
	Ext.onReady(function(){	
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		 document.all.ake010_str.value=sysdate;
		 document.all.ake010_end.value=sysdate;
	});
</script>
<script>
	Ext.onReady(function(){
		odin.setSelectValue("aae016","0");	
	});
</script>
</odin:base>
</body>
</html>

