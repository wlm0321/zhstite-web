<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>军转干或政调企人员救助统计审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
 
<script type="text/javascript" src="JzgzdqRescue.js"></script>
<script type="text/javascript" src="auditStub.js"></script>
<script type="text/javascript" src="getJzgzdqInfoStub.js"></script>
</head>
<body>
<odin:base> 

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:buttonForToolBar isLast="true" text="审核(<U>S</U>)" handler="auditsave" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/jzgzdqrescue/SaveAction.do?method=save" method="post">
<odin:groupBox title="输入查询条件">
<table border="0" id="table1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	<tr>
		<td colspan="2">
			<table>
		    	<tr>
		<odin:textEdit property="aae001" label="&nbsp;&nbsp;&nbsp;&nbsp;年度" disabled="false" size="10"   /> 
 		<odin:select property="eke084" codeType="EKE084" label="发放方式" filter="aaa102 in('1','2')" value="2" disabled="false" size="16" />
		      	</tr>			
		   	</table>
		</td>
		<td colspan="2">
			<table>
		    	<tr>
		<tags:BasicPeopleInfoSimple inputWidth="130" />
 		<odin:select property="lx" label="类别" data="['1','政调企'],['2','企业军转干部']" disabled="false" size="10" />
		      	</tr>			
		   	</table>
		</td>
	</tr>
	<tr>
		<td colspan="2">
			<table>
		    	<tr>
<!--		        	<odin:dateEdit property="aae036bg" label="经办时间" onkeydown="doTab(this)" onblur="doTime(this)" size="15"  />-->
<!--		        	<td nowrap>—</td>-->
<!--		        	<odin:dateEdit property="aae036ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="15"/>-->
						<odin:dateEdit property="aae036bg" label="经办时间" size="12" onchange="startDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="aae036ed" size="12" onchange="endDate(this)" />
		      	</tr>
		   	</table>
		</td>
		<td colspan="1">
			<table>
		    	<tr>
 					<odin:select property="aae016" codeType="AAE016" label="审核状态" filter="aaa102 in('0','1','2')" value="0" size="16" />
		      	</tr>	
		   	</table>
		</td>
		<td colspan="1">
			<table>
		    	<tr>
		        	<odin:select property="eaz051f" codeType="EAZ051" label="账号"  value="1" required="true" size="16" />
		      	</tr>
		   	</table>
		</td>
 		<td><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>  
	</tr>
</table>
</odin:groupBox>

<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
 
<odin:gridSelectColJs name="aae016" codeType="AAE016"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab302" codeType="AAB302"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac175" codeType="EAC175"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac176" codeType="EAC176"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz051" codeType="EAZ051"></odin:gridSelectColJs>
<odin:editgrid property="grid" autoFill="false" width="900" height="420" sm="row" title="待审核列表"  >
	<odin:gridJsonDataModel>
  		<odin:gridDataCol name="check"  />
		<odin:gridDataCol name="aae016" />
		<odin:gridDataCol name="aaz216" />
		<odin:gridDataCol name="aac001" />
		<odin:gridDataCol name="aac003" />
		<odin:gridDataCol name="eac001" />
	    <odin:gridDataCol name="aae135" />
	    <odin:gridDataCol name="akc264" />
		<odin:gridDataCol name="eke032" />
	    <odin:gridDataCol name="lx" />
	    <odin:gridDataCol name="aab004" />
	    <odin:gridDataCol name="aaz001" />
	    <odin:gridDataCol name="aae036" />
	    <odin:gridDataCol name="aae011" />
	    <odin:gridDataCol name="aae008" />
	    <odin:gridDataCol name="aae009" />
	    <odin:gridDataCol name="aae010" />
	    <odin:gridDataCol name="aae116" />
        <odin:gridDataCol name="eaz051" />
		<odin:gridDataCol name="aae013" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
		<odin:gridRowNumColumn />
		  <odin:gridColumn header="selectall" gridName="grid" width="40" dataIndex="check" editor="checkbox" edited="true"/>  
		  <odin:gridColumn header="审核状态" dataIndex="aae016" editor="select" edited="false" width="60"/>
		  <odin:gridColumn header="人员待遇ID" dataIndex="aaz216" hidden="true" />
		  <odin:gridColumn header="人员ID" dataIndex="aac001" hidden="true" />
		  <odin:gridColumn header="姓名" dataIndex="aac003"  width="60"/>
		  <odin:gridColumn header="社保编码" dataIndex="eac001" editor="text" edited="true" width="80"/>
		  <odin:gridColumn header="身份证" dataIndex="aae135" editor="text" edited="true" width="135"/>
		  <odin:gridColumn header="自负金额" dataIndex="akc264" width="80"/>
		  <odin:gridColumn header="救助金额" dataIndex="eke032" width="80"/>
		  <odin:gridColumn header="养老状态" dataIndex="aae116" width="80"/>
		  <odin:gridColumn header="账号类型" dataIndex="eaz051"   editor="select"  codeType="EAZ051"  width="80"/>
		  <odin:gridColumn header="开户银行" dataIndex="aae008"  width="100"/>
		  <odin:gridColumn header="账户户名" dataIndex="aae009"  width="60"/>
		  <odin:gridColumn header="银行帐号" dataIndex="aae010"  width="150"/>
		  <odin:gridColumn header="类别" dataIndex="lx" width="80"/>
		  <odin:gridColumn header="参保单位" dataIndex="aab004" width="150"/>
		  <odin:gridColumn header="单位ID" dataIndex="aaz001" hidden="true" width="80" />
		  <odin:gridColumn header="经办时间" dataIndex="aae036" width="100"/>
		  <odin:gridColumn header="经办人" dataIndex="aae011"  width="80"/>
		  <odin:gridColumn header="备注" dataIndex="aae013" width="100" isLast="true"/>
	</odin:gridColumnModel>
    <odin:gridJsonData>
 		{
        	data:[]
    	}
	</odin:gridJsonData>
</odin:editgrid>
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
			var date=SysParam.sysdate;
		 	document.all.aae036ed.value=date.format('Y-m-d');
	        date.setDate(date.getDate());
			var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
			var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
			var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
			document.all.aae036bg.value=sysdate;
			document.all.aae001.value=date.getFullYear()-1;
			document.all.aac001.value=0;
	});
</script>
</body>
</html>
<tags:SysParam/>

