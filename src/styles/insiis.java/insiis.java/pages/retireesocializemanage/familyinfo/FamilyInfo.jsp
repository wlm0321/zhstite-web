<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>家庭人员信息录入</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>

<script type="text/javascript" src="FamilyInfo.js"></script>
<script type="text/javascript" src="getIf02s_2Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/medicalmgmt/applyespecially/queryItemStub.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<u>Q</u>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>
<odin:form  action="/com/insigma/siis/local/module/retireesocializemanage/familyinfo/SaveAction.do?method=save" method="post">
        <tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys" onPersonCleared=""/>
        <odin:hidden property="aac001"/>
		<odin:hidden property="aac003"/>
		<odin:hidden property="aac004"/>
		<odin:hidden property="aae135"/>
		<odin:hidden property="aac006"/>
		
		<div id="faimlyinfo">
			 <odin:toolBar property="myToolBar1">
			 			<odin:fill></odin:fill> 
			 			<odin:separator /> 
						<odin:buttonForToolBar text="增加" handler="add1" ></odin:buttonForToolBar> 
						<odin:separator />
						<odin:buttonForToolBar text="减少" handler="reduce1" ></odin:buttonForToolBar> 
						<odin:separator />
						<odin:buttonForToolBar text="编辑" handler="edit1" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>		
	
	<odin:gridSelectColJs name="aac003" codeType="AAC003"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aac006" codeType="AAC006"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aae005" codeType="AAE005"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aaa156" codeType="AAA156"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa011" codeType="IFA011"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa012" codeType="IFA012"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa003" codeType="IFA003"></odin:gridSelectColJs>
	<odin:editgrid property="grid1" title="配偶情况" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar1"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="200" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="sign"/>
		  <odin:gridDataCol name="aac001_2" />
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aac006" />
		  <odin:gridDataCol name="aae005"/>
		  <odin:gridDataCol name="aae007"/>
		  <odin:gridDataCol name="ifa011"/>
		  <odin:gridDataCol name="ifa012"/>
		  <odin:gridDataCol name="ifa013"/>
		  <odin:gridDataCol name="ifa003" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		 <odin:gridColumn header="selectall" gridName="grid1"   dataIndex="check" width="40"  editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="标记"  dataIndex="sign" hidden="true"/>  <!--该标记用于修改,记录的标记 0 不变 1增加 2修改-->
		  <odin:gridColumn  header="人员ID"  dataIndex="aac001_2" hidden="true"/>
		  <odin:gridColumn  header="姓名"  dataIndex="aac003"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="关系"  dataIndex="aaa156" codeType="AAA156" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  header="联系电话"  dataIndex="aae005"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="邮编"  dataIndex="aae007"  width="80" hidden="true"/>
		  <odin:gridColumn  header="现工作单位"  dataIndex="ifa011"  editor="text" edited="false" width="120"/>
		  <odin:gridColumn  header="目前状况"  dataIndex="ifa012" codeType="IFA012" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  header="家庭详细地址"  dataIndex="ifa013" hidden="true"/>
		  <odin:gridColumn  header="健康状况" dataIndex="ifa003" codeType="IFA003"  editor="select" edited="false" width="90" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid>
	
		 
			 <odin:toolBar property="myToolBar2">
						<odin:fill></odin:fill> 
			 			<odin:separator /> 
						<odin:buttonForToolBar text="增加" handler="add2" ></odin:buttonForToolBar> 
						<odin:separator />
						<odin:buttonForToolBar text="减少" handler="reduce2" ></odin:buttonForToolBar> 
						<odin:separator />
						<odin:buttonForToolBar text="编辑" handler="edit2" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>				
	<odin:gridSelectColJs name="aac003" codeType="AAC003"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aaa156" codeType="AAA156"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa011" codeType="IFA011"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="ifa013" codeType="IFA013"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aae005" codeType="AAE005"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aae007" codeType="AAE007"></odin:gridSelectColJs>
	<odin:editgrid property="grid2" title="家庭其他成员信息" collapsible="false" bbarId="pagetoolbar" topBarId="myToolBar2"  isFirstLoadData="true"  url="/common/pageQueryAction.do?method=query" width="765" height="200" pageSize="300" autoFill="false">
		<odin:gridJsonDataModel id="" root="data" totalProperty="totalCount">
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="sign"/>
		  <odin:gridDataCol name="aac001_2" />
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aaa156" />
		  <odin:gridDataCol name="ifa011"/>
		  <odin:gridDataCol name="ifa012"/>
		  <odin:gridDataCol name="ifa003"/>
		  <odin:gridDataCol name="ifa013"/>
		  <odin:gridDataCol name="aae005"/>
		  <odin:gridDataCol name="aae007" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		 <odin:gridColumn header="selectall" gridName="grid2"   dataIndex="check" width="40"  editor="checkbox" edited="true"/>
		    <odin:gridColumn  header="标记"  dataIndex="sign" hidden="true"/>  <!--该标记用于修改,记录的标记 0 不变 1增加 2修改-->
		  <odin:gridColumn  header="人员ID"  dataIndex="aac001_2" hidden="true"/>
		  <odin:gridColumn  header="姓名"  dataIndex="aac003"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="关系"  dataIndex="aaa156" codeType="AAA156" editor="select" edited="false" width="80"/>
		  <odin:gridColumn  header="现工作单位"  dataIndex="ifa011"  editor="text" edited="false" width="120"/>
		  <odin:gridColumn  header="目前状况"  dataIndex="ifa012"  hidden="true"/>
		  <odin:gridColumn  header="健康状况"  dataIndex="ifa003"  hidden="true"/>
		  <odin:gridColumn  header="家庭详细地址"  dataIndex="ifa013"  editor="text" edited="false" width="180"/>
		  <odin:gridColumn  header="联系电话"  dataIndex="aae005"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="邮编" dataIndex="aae007"  editor="select" edited="true"  width="90" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		
		
		
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid>
		</div>
		
		<odin:groupBoxNew contentEl="faimlyinfo" property="mygroupBox3" title="家庭情况" collapsible="true"></odin:groupBoxNew>
 

</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
	});
</script>
</body>
</html>
<tags:SysCalControl/>

