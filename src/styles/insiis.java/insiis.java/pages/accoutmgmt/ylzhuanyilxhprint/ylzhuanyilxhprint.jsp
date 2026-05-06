<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%	
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
	response.setCharacterEncoding("GBK");
%>
   
<odin:head/>
<odin:MDParam></odin:MDParam> 
<script type="text/javascript" src="ylzhuanyilxhprint.js"></script>
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
</head>
<body> 

<odin:base>

<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>


	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="查询"  handler="setValue" iconCls="iconToolBarBtnClearall"/>	
		<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
		<odin:buttonForToolBar isLast="true" text="打印(<u>S</u>)"  handler="selePrint" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	<table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
	</table>
	<tags:BasicEmpInfo onPersonSelected="select1" onPersonCleared=""/>
	
	<odin:form action="/com/insigma/siis/local/module/accoutmgmt/zhuanyiprint/SaveAction.do?method=save">
	  <odin:hidden property="aaz002" />
	  <odin:hidden property="aac001" />
	  <odin:hidden property="aac077" />
	  <odin:hidden property="aae013" />
	  <odin:hidden property="aac003" />
	  <odin:hidden property="eac001" />
	</odin:form>

	   <odin:groupBox title="查寻信息">
	   		<table>
	   			<tr>
	   				<odin:dateEdit property="aae002a" label="业务期(起)"></odin:dateEdit>
	   				<odin:dateEdit property="aae002b" label="业务期(终)"></odin:dateEdit>
	   				<odin:hidden property="eie001f" value="0"/>
	   				<odin:select property="flag" label="是否未打印" data="['1','已打印'],['0','未打印'],['2','所有']"></odin:select>
	   				
	   			
	   			</tr>
	   			<tr>
	   				<odin:select property="aab301" label="行政区划" codeType="AAB301"  filter="aaa102 in('330402','330411')"/>
	   			</tr>
	   		</table>
	   </odin:groupBox>
	    <odin:toolBar property="myToolBar">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="全选" handler="seleAll" isLast="true"  ></odin:buttonForToolBar>
		 						
</odin:toolBar>
		<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false"  topToolBar="myToolBar"
			width="780" height="470" pageSize="500" url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			    <odin:gridDataCol name="nump"/>
			    <odin:gridDataCol name="dysj"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="eac001"/>
				<odin:gridDataCol name="aae013"/>
				<odin:gridDataCol name="aac001"/>
	  			<odin:gridDataCol name="aac077"/> 
				<odin:gridDataCol name="aaz002" isLast="true"/> 
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn />
				<odin:gridColumn  header="选择" dataIndex="isselect" editor="checkbox" edited="true"/>
				<odin:gridColumn  header="打印" width="60" dataIndex="nump" edited="false" renderer="opsenoToRollbackUrl" />
				<odin:gridColumn  header="最近打印时间" width="140" dataIndex="dysj" />
	  			<odin:gridColumn  header="姓名" width="80" dataIndex="aac003"  edited="false"/>
	  			<odin:gridColumn  header="社保编码" width="60" dataIndex="eac001"  edited="false"/>
	  			<odin:gridColumn  header="备注(原参保地手册号)" width="60" dataIndex="aae013"  edited="false"/>	
	 			<odin:gridColumn  header="转出地社保名称" width="100" dataIndex="aac077" edited="false"/>
	 			<odin:gridColumn  header="人员ID" width="80" dataIndex="aac001" edited="false" hidden="true"/>
	  			<odin:gridColumn  header="业务流水号" width="80" dataIndex="aaz002" edited="false" hidden="true" isLast="true"/>	
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool>
	

</odin:base>
<script >   
   Ext.onReady(function(){		
		var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
                 
</script>
</body>
</html>

