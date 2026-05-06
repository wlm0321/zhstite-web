<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退职村干部年限登记</title>
<odin:head/>
<script type="text/javascript" src="JubaoResignMonthReg.js"></script>
<script type="text/javascript" src="geticncStub.js"></script>
<script type="text/javascript" src="geticn8Stub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>E</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:separator></odin:separator>
	<odin:buttonForToolBar text="保存(仅登记)"  handler="save1" iconCls="iconToolBarBtnSave"/>
	<odin:separator></odin:separator>
	<odin:buttonForToolBar isLast="true" text="保存(发送银行数据)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<tags:SysParam/>
<odin:form action="/com/insigma/siis/local/module/suburbiamgmt/jubaoresignmonthreg/SaveAction.do?method=save" method="post">
<table >

		 <tr align="left">
		 	<odin:textEdit property="enc110" label="档案编号" required="true"></odin:textEdit>
		 	<odin:hidden property="aac001"/>
		 	<odin:hidden property="flag"/>
		 </tr>
</table>
<table width="100%" align="center">

	
		 <tr>
			<td>
			<odin:gridSelectColJs name="enc001" codeType="ENC001"></odin:gridSelectColJs>
			<odin:toolBar property="myToolBar">
			  <odin:separator />
			  <odin:fill></odin:fill>
			  <odin:separator />
			  <odin:buttonForToolBar text="增加" handler="add"   isLast="true"></odin:buttonForToolBar>
			</odin:toolBar>

				<odin:gridSelectColJs name="aab301" codeType="AAB301"></odin:gridSelectColJs>
				<odin:gridSelectColJs name="eab009" codeType="EAB009"></odin:gridSelectColJs>
				
			   <odin:editgrid property="list" title="村干部年限"  topBarId="myToolBar" width="778" height="180" afteredit="calc" autoFill="true">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="aaz308" />
						<odin:gridDataCol name="enc001" />
						<odin:gridDataCol name="aae007"	/>
						<odin:gridDataCol name="aae008"	/>
						<odin:gridDataCol name="aae009"	/>
						<odin:gridDataCol name="aab301" />
						<odin:gridDataCol name="eab090" />
						<odin:gridDataCol name="eab030" />
						<odin:gridDataCol name="aac020" />
						<odin:gridDataCol name="year" isLast = "true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
					  	<odin:gridRowNumColumn/>
					  	<odin:gridColumn header="aaz308" width="80" dataIndex="aaz308"  hidden ="true"/>
					  	<odin:gridColumn header="人员类别" width="80" dataIndex="enc001" codeType="ENC001" editor="select" edited="false"/>	
					  	<odin:gridColumn header="开始时间" width="80" dataIndex="aae007" editor="text" edited="true"/>
					  	<odin:gridColumn header="结束时间" width="80" dataIndex="aae008" editor="text" edited="true"/>
					  	<odin:gridColumn header="总月数" width="80" dataIndex="aae009"  hidden="true"  edited="false"/>
					  	<odin:gridColumn header="年限" width="80" dataIndex="year"    edited="false"/>
					  	<odin:gridColumn header="行政区" width="80" dataIndex="aab301" codeType="AAB301" edited="true" editor="select"/>
					  	<odin:gridColumn header="乡镇/街道" width="80" dataIndex="eab009" codeType="EAB009" edited="true" editor="select"/>
					  	<odin:gridColumn header="村/社区" width="150" dataIndex="eab030"  edited="true" editor="text"/>
					  	<odin:gridColumn header="职务" width="120" dataIndex="aac020"  isLast = "true"  edited="true" editor="text"/>
					</odin:gridColumnModel>		
					<odin:gridJsonData>    
				        {
					        data:[]       
					    }
				    </odin:gridJsonData> 	
				</odin:editgrid>
				
					
				
		<odin:grid property="list2"   topBarId="ToolBar"       title="222信息"   width="778" height="200"   autoFill="false"     >
		 <odin:gridJsonDataModel>
   				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="enc001" />
				<odin:gridDataCol name="kssj"/>
				<odin:gridDataCol name="jssj"/>
				<odin:gridDataCol name="jfnx"/>	
				<odin:gridDataCol name="jfys" />
				<odin:gridDataCol name="grzh"/>
				<odin:gridDataCol name="zfbt" />
				
				<odin:gridDataCol name="jfbt" isLast = "true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />
						<odin:gridColumn header="人员ID" width="80" dataIndex="aac001"  hidden ="true"/>
					  	<odin:gridColumn header="人员类别" width="100" dataIndex="enc001" codeType="ENC001" editor="select" />	
					  	<odin:gridColumn header="缴费年限" width="80" dataIndex="jfnx" />
					  	<odin:gridColumn header="缴费月数" width="80" dataIndex="jfys" hidden ="true"/>
					  	<odin:gridColumn header="个人账户" width="80" dataIndex="grzh" />
					  	<odin:gridColumn header="政府补贴" width="80" dataIndex="zfbt" />
					  	<odin:gridColumn header="缴费年限补贴" width="80" dataIndex="jfbt" />
					  	<odin:gridColumn header="开始时间" width="80" dataIndex="kssj" />
					  	<odin:gridColumn header="结束时间" width="80" dataIndex="jssj" isLast = "true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
        {
	        data:[]
	    }
		</odin:gridJsonData>  		
		</odin:grid>
		
	 
		</td>
	</tr>

</table>
</odin:form>
</odin:base>
<script type="text/javascript">

Ext.onReady(function(){
	add();
});

</script>
</body>
</html>
<odin:MDParam></odin:MDParam>


