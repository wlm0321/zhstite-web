<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员中断信息审核</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
<script type="text/javascript" src="saveToNetStub.js"></script>
<script type="text/javascript" src="getOrganizationInfoStub.js"></script>
<script type="text/javascript" src="getErrorStub.js"></script>
<script type="text/javascript" src="netinsureterminatDDGS.js"></script>
<script type="text/javascript" src="getPerInsuerTerminatInfoStub.js"></script>
<style >
#div1{
	position:absolute; 
	z-index:2;
	left:0px;
 	top:10%;
	
}
#div2{
 	position:absolute; 
 	left:0px;
	top:10%;
}
#div3{
 	position:absolute;
 	left:0px;
 	width:100%;
	top:7%;
	text-align:center;
}
#lab1{
 		 align:center;
 		 color: blue;
}
</style>
</head>
<body>
<odin:base>
	
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>		
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="业务输入区"/>
			<odin:fill/>
			<odin:opLogButtonForToolBar/>
			<odin:buttonForToolBar text="人员选择窗口" handler="ryxz" />
			<odin:buttonForToolBar text="重选查询条件" handler="xmxz" />
			<odin:buttonForToolBar text="审查" handler="check"/>
			<odin:buttonForToolBar  text="审核不通过(<u>V</S>)" handler="saveFail" iconCls="iconToolBarBtnSave" />
			<odin:buttonForToolBar isLast="true" text="审核通过(<u>S</S>)" handler="onSave" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>

	<odin:form action="/com/insigma/siis/local/module/netdeclare/netinsureterminatDDGS/SaveAction.do?method=save" method="post">
	<table>
		<tr>
			<td height="2" >&nbsp;</td>
		</tr>
	</table>
		<div id='div3'>
			<label id='lab1'>tip:请选择要审核的单位（可多选）</label>
		</div>
			<div id='div1'>
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<odin:tabLayOut />
				<tr>
					<odin:dateEdit property="cae005_1" label="开始时间" />
					<odin:dateEdit property="cae005_2" label="结束时间" />
					<td><odin:button text="查询" handler="getDanWei" /></td>
				</tr>
				<odin:hidden property="aaz001s_" />
				<odin:hidden property="grid1Data"/>
				<odin:hidden property="saveData"/>
				<odin:hidden property="aaa"/>
				<odin:hidden property="aaz001"/>
				<odin:hidden property="aac001"/>
				<odin:hidden property="rizhi"/>
				<odin:hidden property="biaoji"/>
			</table>

					<odin:gridSelectColJs name="aab023" codeType="AAB023"></odin:gridSelectColJs>
					<odin:editgrid property="grid2" title="申报单位" width="780"  autoFill="false" url="/common/pageQueryAction.do?method=query">
					<odin:gridJsonDataModel>
						  <odin:gridDataCol name="check" />
						  <odin:gridDataCol name="aaz001" />
						  <odin:gridDataCol name="aab001" />
						  <odin:gridDataCol name="aab004" />
						  <odin:gridDataCol name="aab023" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
					<odin:gridColumn header="selectall" width="30" dataIndex="check" gridName="grid2" editor="checkbox" edited="true" />
					<odin:gridColumn   header="单位编码" dataIndex="aab001"  width="150" />
					<odin:gridColumn   header="单位内码" hidden="true" width="80" dataIndex="aaz001" /> 
					<odin:gridColumn   header="单位名称" width="350" dataIndex="aab004" />
					<odin:gridColumn   header="主管部门" dataIndex="aab023" width="200" editor="select" edited="false" isLast="true"/>
					</odin:gridColumnModel>
					<odin:gridJsonData>
						{
					        data:[]
					    }
					</odin:gridJsonData>		
					</odin:editgrid>
					</div>	
		<div id="div2" style="display:none">

		 <odin:editgrid property="grid1" autoFill="false" title="待审核列表" rowDbClick="doDbClick"  url="/common/pageQueryAction.do?method=query"
		      width="780" height="400" isFirstLoadData="true" >
		<odin:gridJsonDataModel >
		     <odin:gridDataCol name="check" />
		 	 <odin:gridDataCol name="cae001" />
		     <odin:gridDataCol name="error" />
		     <odin:gridDataCol name="flag" />
		  	<odin:gridDataCol name="cae005"/>
		  	<odin:gridDataCol name="eac001"/>
		  	<odin:gridDataCol name="aac001"/>
		  	<odin:gridDataCol name="aab001"/>
		  	<odin:gridDataCol name="aab004"/>
		  	<odin:gridDataCol name="aaz001"/>
		  	<odin:gridDataCol name="aac003"/>
		  	<odin:gridDataCol name="aae135" />
		  	<odin:gridDataCol name="aae035" />
		  	<odin:gridDataCol name="aae160" />
		  	<odin:gridDataCol name="cae009" isLast="true"/>
		  	</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn header="selectall" width="30" dataIndex="check" gridName="grid1" editor="checkbox" edited="true" />
		  <odin:gridColumn  header="序列号"  dataIndex="cae001" width="50" hidden="true"/>
		  <odin:gridColumn header="审查结果" dataIndex="error" width="100"/>
		  <odin:gridColumn  hidden="true" dataIndex="flag" />
		  	<odin:gridColumn  header="操作时间" dataIndex="cae005" width="80" />
		  	<odin:gridColumn  header="人员编码" dataIndex="eac001"  width="80"/>
		  	<odin:gridColumn   dataIndex="aac001"  hidden="true"/>
		  	<odin:gridColumn  dataIndex="aaz001" hidden="true"/>
		  	<odin:gridColumn   header="姓名" dataIndex="aac003" width="60"/>
		  	<odin:gridColumn   header="单位编码" dataIndex="aab001" width="60"/>
		  	<odin:gridColumn   header="单位名称" dataIndex="aab004" width="130"/>
		  	<odin:gridColumn  header="身份证" dataIndex="aae135"  width="140" />
		  	<odin:gridColumn  header="中断时间" dataIndex="aae035"  width="80" />
		  	<odin:gridColumn  header="中断原因" dataIndex="aae160"  width="150" />
		  	<odin:gridColumn  header="备注" width="140" dataIndex="cae009" edited="true" editor="text" isLast="true"/>
		  	
		 </odin:gridColumnModel>	
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>		
		</odin:editgrid>
		</div>
		
	</odin:form>
<script>
	Ext.onReady(function(){
	   var aac001 = "";
	   var aaz001 = "";
	   var cae005 = "";
	   //getPerInsuerTerminatInfo(aac001,aaz001,cae005,getPerInsuerTerminatInfoSucc,null);
	   //getOrganizationInfo(aaz001,cae005,getOrganizationInfoSucc,null);
	   getDanWei();
	});
</script>
</odin:base>
</body>
</html>


