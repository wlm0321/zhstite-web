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
<script type="text/javascript" src="getOrganizationInfo2Stub.js"></script>
<script type="text/javascript" src="getErrorStub.js"></script>
<script type="text/javascript" src="NetPerInsureTerminat.js"></script>
<script type="text/javascript" src="getPerInsuerTerminatInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/netdeclare/netnewaddregverify/getAab301InfoStub.js"></script>
<script type="text/javascript" src="getAaz001Stub.js"></script>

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
			<odin:buttonForToolBar  text="清空" handler="clear" />
			<odin:buttonForToolBar text="审查" handler="check"/>
			<odin:buttonForToolBar  text="审核不通过(<u>V</S>)" handler="saveFail" iconCls="iconToolBarBtnSave" />
			<odin:buttonForToolBar isLast="true" text="审核通过(<u>S</S>)" handler="save" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<odin:form action="/com/insigma/siis/local/module/netdeclare/netinsureterminat/SaveAction.do?method=save" method="post">
	<table>
		<tr>
			<td height="2" >&nbsp;</td>
		</tr>
	</table>
		<odin:groupBox title="网上申报查询条件">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<tags:BasicCorpInfoSimple  dispWidth="540" selectFailure="orgSearch" selectSuccess="getOrgInfo"/>
				</tr>
		        <tr>
		         	<odin:hidden property="falg"/>
				    <odin:dateEdit  property="cae005" label="操作时间" />
				    <td> <odin:button text="查询"  handler="getInfo"/></td>
		        </tr>
		        
	  		<odin:hidden property="aab001_" />
	  		<odin:hidden property="aab004_" />
	  		<odin:hidden property="aab301_"/>
			</table>
		</odin:groupBox>
	
<odin:groupBoxNew contentEl="div_ab02" property="list2grid" collapsible="true"></odin:groupBoxNew>

<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="南湖区" handler="nanhuInfo"  ></odin:buttonForToolBar>
 			<odin:buttonForToolBar text="秀洲区" handler="xiuzhouInfo"  isLast="true"></odin:buttonForToolBar>	
		</odin:toolBar>
<odin:gridSelectColJs name="eab009" codeType="EAB009"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab301" codeType="AAB301"></odin:gridSelectColJs>
<div id="div_ab02">
<odin:editgrid property="grid2" title="申报单位" rowDbClick="doDbClick_ab02"
width="780" height="150" autoFill="false" topBarId="myToolBar">
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aaz001" />
	  <odin:gridDataCol name="aab001" />
	  <odin:gridDataCol name="aab004" />
	  <odin:gridDataCol name="eab009" />
	  <odin:gridDataCol name="aab301" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridColumn   header="单位编码" dataIndex="aab001"  width="80" />
<odin:gridColumn   header="单位内码" hidden="true" width="80" dataIndex="aaz001" /> 
<odin:gridColumn   header="单位名称" width="250" dataIndex="aab004" />
<odin:gridColumn   header="主管部门" dataIndex="eab009" width="100" editor="select" edited="false"/>
<odin:gridColumn   header="行政区划" dataIndex="aab301" width="100" editor="select" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</div>	

<odin:groupBoxNew contentEl="div_ab01" property="list1grid" collapsible="true"></odin:groupBoxNew>
<div id="div_ab01">
		<odin:gridSelectColJs name="aae160s" codeType="AAE160"></odin:gridSelectColJs>
		 <odin:editgrid property="grid1" autoFill="false" title="待审核列表" rowDbClick="doDbClick" 
		      width="780" height="400" isFirstLoadData="true" >
		<odin:gridJsonDataModel >
		     <odin:gridDataCol name="check" />
		 	 <odin:gridDataCol name="cae001" />
		     <odin:gridDataCol name="error" />
		     <odin:gridDataCol name="flag" />
		  	<odin:gridDataCol name="cae0005"/>
		  	<odin:gridDataCol name="eac001"/>
		  	<odin:gridDataCol name="aac001"/>
		  	<odin:gridDataCol name="aab001"/>
		  	<odin:gridDataCol name="aab004"/>
		  	<odin:gridDataCol name="aaz001"/>
		  	<odin:gridDataCol name="aac003"/>
		  	<odin:gridDataCol name="aae135" />
		  	<odin:gridDataCol name="aae035" />
		  	<odin:gridDataCol name="aae160" />
		  	<odin:gridDataCol name="aae160s"/>
		  	<odin:gridDataCol name="cae009" isLast="true"/>
		  	</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn header="selectall" width="30" dataIndex="check" gridName="grid1" editor="checkbox" edited="true" />
		  <odin:gridColumn  header="序列号"  dataIndex="cae001" width="50" hidden="true"/>
		  <odin:gridColumn header="审查结果" dataIndex="error" width="100"/>
		  <odin:gridColumn  hidden="true" dataIndex="flag" />
		  	<odin:gridColumn  header="操作时间" dataIndex="cae0005" width="80" />
		  	<odin:gridColumn  header="人员编码" dataIndex="eac001"  width="80"/>
		  	<odin:gridColumn   dataIndex="aac001"  hidden="true"/>
		  	<odin:gridColumn  dataIndex="aaz001" hidden="true"/>
		  	<odin:gridColumn   header="姓名" dataIndex="aac003" width="60"/>
		  	<odin:gridColumn   header="单位编码" dataIndex="aab001" width="60"/>
		  	<odin:gridColumn   header="单位名称" dataIndex="aab004" width="130"/>
		  	<odin:gridColumn  header="身份证" dataIndex="aae135"  width="140" />
		  	<odin:gridColumn  header="中断时间" dataIndex="aae035"  width="80" />
		  	<odin:gridColumn  header="中断原因" dataIndex="aae160s"  width="150" editor="select" />
		  	<odin:gridColumn  header="中断原因" hidden="true" dataIndex="aae160"  width="150" />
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
	   getOrganizationInfo(aaz001,cae005,getOrganizationInfoSucc,null);
	});
</script>
</odin:base>
</body>
</html>


