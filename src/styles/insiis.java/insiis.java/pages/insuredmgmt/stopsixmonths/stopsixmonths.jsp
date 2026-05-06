<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
</head>
<body>
<odin:base>
<script type="text/javascript" src="findOPSENOStub.js"></script>
<script type="text/javascript" src="saveStub.js"></script>
<script type="text/javascript" src="stopsixmonths.js"></script>
<script type="text/javascript" src="findStopInfoStub.js"></script>
<tags:ShortcutKey />
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar text="查询(<u>Q</u>)" handler="query" iconCls="iconToolBarBtnQuery" isLast="true"/>
	</odin:toolBar>
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared="" />
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/stopsixmonths/StopsaveAction.do?method=stopsave" method="post">
<odin:hidden property="aac003" />
<odin:hidden property="aac001"/>
<!--<odin:groupBox title="查询条件(时间位6位数如：201701)">
<table>
	<tr>
		<odin:textEdit property="strat" label="开始时间" ></odin:textEdit>
		<odin:textEdit property="end" label="结束时间"></odin:textEdit>
		<odin:select property="eac171" label="中断类型" codeType="EAC171"></odin:select>
	</tr>
	<tr>
		<odin:textEdit property="zdys" label="中断月数"></odin:textEdit>
	</tr>
</table>
</odin:groupBox>
--><odin:toolBar  property="gridToolBar">
	 <odin:separator/>
  	<odin:buttonForToolBar text="停保6个月" iconCls="add"   cls="x-btn-text-icon"  tooltip="停保6个月" handler="stopSave"></odin:buttonForToolBar>
	<odin:separator/>
	<odin:buttonForToolBar text="暂不停保" iconCls="add" isLast="true" cls="x-btn-text-icon"   tooltip="暂不停保" handler="keepSave"></odin:buttonForToolBar> 
</odin:toolBar>  
<odin:gridSelectColJs name="eac160" codeType="EAC160" ></odin:gridSelectColJs>	  
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:editgrid property="stopInfo" title="停保人员信息——双击可以查看日志" width="784" height="450"   topBarId="gridToolBar" autoFill="false" url="/common/pageQueryAction.do?method=query" rowDbClick="getChangeInfo">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" type="boolean"/>
  <odin:gridDataCol name="aac001" type="int"/>   
   <odin:gridDataCol name="aaz308" type="int"/>  
  <odin:gridDataCol name="aae140" type="string"/>
  <odin:gridDataCol name="eac001" type="int"/>
  <odin:gridDataCol name="aae135" type="string"/>
  <odin:gridDataCol name="aac003" type="string"/>
   <odin:gridDataCol name="aaz002" />
      <odin:gridDataCol name="aae002" />
  <odin:gridDataCol name="eac160" type="string" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall"   dataIndex="check"  gridName="stopInfo" editor="checkbox" width="40" edited="false" checkBoxClick="checkBoxClick"  checkBoxSelectAllClick="allcheckBoxClick"/>
	<odin:gridColumn dataIndex="aac001" header="人员ID" width="100" hidden="true"  ></odin:gridColumn>
	<odin:gridColumn dataIndex="aaz308" hidden="true"></odin:gridColumn>
	<odin:gridColumn  header="业务ID" width="100" hidden="false"   dataIndex="aaz002"  edited="false" ></odin:gridColumn>
	<odin:gridColumn  header="险种"  width="100" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
	<odin:gridColumn dataIndex="eac001" header="社保编码" width="100" edited="false" renderer="changeToUrl3"></odin:gridColumn>
	<odin:gridColumn dataIndex="aae135" header="身份证" width="150"></odin:gridColumn>
	<odin:gridColumn dataIndex="aac003" header="姓名" width="100"  edited="false" ></odin:gridColumn>
		<odin:gridColumn dataIndex="aae002" header="办理业务期" width="100"  edited="false" ></odin:gridColumn>
	<odin:gridColumn dataIndex="eac160" header="是否停保" width="100" codeType="EAC160" hidden="true" edited="false" isLast="true"></odin:gridColumn>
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
	var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>


