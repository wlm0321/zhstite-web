<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>军转干或政调企人员维护审核模块</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
 
<script type="text/javascript" src="Jzgzdq.js"></script>
<script type="text/javascript" src="auditStub.js"></script>
<script type="text/javascript" src="getJzgzdqInfoStub.js"></script>
</head>
<body>
<odin:base> 

<odin:hidden property="aae016"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="auditsave" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="clear"/>

<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="aae016"/>
 
<odin:gridSelectColJs name="aab302" codeType="AAB302"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac175" codeType="EAC175"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac176" codeType="EAC176"></odin:gridSelectColJs>
<odin:editgrid property="grid" autoFill="false" width="784" height="420" sm="row" title="待审核列表">
	<odin:gridJsonDataModel>
  		<odin:gridDataCol name="check" />
		<odin:gridDataCol name="aaz401" />
		<odin:gridDataCol name="aac001" />
		<odin:gridDataCol name="eac001" />
		<odin:gridDataCol name="aac003" />
	    <odin:gridDataCol name="aae135" />
	    <odin:gridDataCol name="aab302" />
		<odin:gridDataCol name="eac175" />
	    <odin:gridDataCol name="eac176" />
	    <odin:gridDataCol name="aae011" />
	    <odin:gridDataCol name="aae036" />
		<odin:gridDataCol name="aae006" />
		<odin:gridDataCol name="aae013" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
		<odin:gridRowNumColumn />	
		  <odin:gridColumn header="选择" width="40" dataIndex="check" editor="checkbox" edited="true"/>  
		  <odin:gridColumn header="人员待遇ID" dataIndex="aaz401" hidden="true" />
		  <odin:gridColumn header="人员ID" dataIndex="aac001" hidden="true" />
		  <odin:gridColumn header="社保编码" dataIndex="eac001" editor="text" edited="true" width="80"/>
		  <odin:gridColumn header="姓名" dataIndex="aac003"  width="80"/>
		  <odin:gridColumn header="身份证" dataIndex="aae135" editor="text" edited="true" width="135"/>
		  <odin:gridColumn header="主管单位" dataIndex="aab302" editor="select" codeType="AAB302" width="100"/>
		  <odin:gridColumn header="企业军转干部" dataIndex="eac175" hidden="true" editor="select" codeType="EAC175" width="100"/>
		  <odin:gridColumn header="政调企退休人员" dataIndex="eac176" editor="select" codeType="EAC176" width="100"/>
		  <odin:gridColumn header="经办人" dataIndex="aae011"  width="100"/>
		  <odin:gridColumn header="经办时间" dataIndex="aae036" width="100"/>
		  <odin:gridColumn header="家庭地址" dataIndex="aae006" width="100"/>
		  <odin:gridColumn header="备注" dataIndex="aae013" width="100" isLast="true"/>
	</odin:gridColumnModel>
    <odin:gridJsonData>
 		{
        	data:[]
    	}
	</odin:gridJsonData>		
</odin:editgrid>

</odin:base>
<script>
	Ext.onReady(function(){
		document.all.aae016.value='0';
		query();
	});
</script>
</body>
</html>

