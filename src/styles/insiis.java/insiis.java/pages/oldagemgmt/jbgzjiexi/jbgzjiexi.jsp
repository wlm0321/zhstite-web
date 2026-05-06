<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>居保个人账户结息</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="jbgzjiexi.js"></script>
<script type="text/javascript" src="getPersonInfoStub.js"></script>
<script type="text/javascript" src="PcheckAc43Aae140Stub.js"></script>
</head>
<body>
<odin:base>
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清空(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
			<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
			<odin:buttonForToolBar text="打印(<U>P</U>) "handler="Print" iconCls="iconToolBarBtnPrint"></odin:buttonForToolBar>
			<odin:buttonForToolBar isLast="true" text="结息(<u>S</S>)" handler="onSave" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<odin:form action="/com/insigma/siis/local/module/oldagemgmt/jbgzjiexi/SaveAction.do?method=save" method="post" >
			<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
        </table>	
		
		<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
			   
			   <odin:groupBox title="单位批量查询查询" >
			    <table width="100%" border="0" cellpadding="0" cellspacing="10">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getUnits" selectFailure="orgSearch" dispWidth="450"/>
			   </tr>
		    </table>
		    </odin:groupBox>
			<odin:groupBox title="结息条件">
			<table>
			 <odin:hidden property="aaz159"/>
			 <tr>
			    <td>
			    <odin:select property="eac040" label="结算类型" required="true" value='1' codeType="EAC040"filter ="aaa102 ='1'" />
			    </td>
			    <td>
			     <odin:dateEdit property="eac038" label="结算年月" required="true" format="Ym" />
			    </td>
			 	 <td>
			 	 <odin:textEdit property="aae001" label="打印年度" required="true" />
			 	 </td>		 
			 </tr>
			</table>
		</odin:groupBox>
		
		<table>
		<tr>
	
		<odin:hidden property="aac001"/>
	
		</tr>
		</table>
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:editgrid property="grid1" autoFill="false" title="居保个帐结息" width="778" height="380">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check"/>
   <odin:gridDataCol name="eac001"/>
   <odin:gridDataCol name="aac001"/>
   <odin:gridDataCol name="aac003"/>
   <odin:gridDataCol name="aae140"/>
   <odin:gridDataCol name="eac040"/>
   <odin:gridDataCol name="eac038"/>
   <odin:gridDataCol name="aaz001"/>
   <odin:gridDataCol name="aaz159"/>
   <odin:gridDataCol name="aae135" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
	<odin:gridColumn header="selectall" gridName="grid1"  hidden="true" dataIndex="check" width="80"  editor="checkbox" edited="true"/>
   <odin:gridColumn  header="人员编码" dataIndex="eac001"     width="100"/>  
    <odin:gridColumn  header="姓名" dataIndex="aac003"    width="70"/>
       <odin:gridColumn  header="社保险种" dataIndex="aae140"  editor="select" codeType="AAE140" width="150"/>
   <odin:gridColumn  header="eac040" dataIndex="eac040"   hidden="true"  width="70"/>
       <odin:gridColumn  header="eac038" dataIndex="eac038"   hidden="true"  width="70"/>
   <odin:gridColumn  header="aaz001" dataIndex="aaz001"   hidden="true"  width="70"/>
  <odin:gridColumn  header="aac001" dataIndex="aac001"   hidden="true"  width="70"/>
  <odin:gridColumn  header="aaz159" dataIndex="aaz159"   hidden="true"  width="70"/> 
<odin:gridColumn  header="身份证号码" dataIndex="aae135"  isLast="true"  width="200"/>
</odin:gridColumnModel>
<odin:gridJsonData>    
        {
	        data:[]       
	    }
</odin:gridJsonData>		
</odin:editgrid>		
</odin:form>
<script>
	Ext.onReady(function(){
	odin.setSelectValue("eac040","1");	
	var date=SysParam.sysdate;
  document.all.eac038.value=date.format("201012",'Ym');
		
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

