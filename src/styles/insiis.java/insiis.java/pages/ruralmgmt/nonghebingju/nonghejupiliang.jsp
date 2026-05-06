<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保退休待遇核定</title>
<odin:head/>
<script type="text/javascript" src="nonghejupiliang.js"></script>


<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:form action="/com/insigma/siis/local/module/ruralmgmt/NongBHeJuBpl/SaveAction.do?method=save" method="post">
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
	<odin:buttonForToolBar text="查询(<U>C</U>)"  handler="getinfo"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="查询信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>		   		
				<tr> 
		    		<odin:dateEdit property="kssj" label="查询开始时间" format="Ymd" />
		    		<odin:dateEdit property="jssj" label="查询结束时间" format="Ymd" readonly="false" />
		   			<odin:hidden property="aac001"/>
		   			<odin:hidden property="saveDate"/>
		   			<odin:hidden property="rizhi"/>	 
		   			 			
		   		</tr>
			   <tr>
		   			
			   </tr>
			   <tr>
			   		

			   </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>

</table>

	

<odin:gridWithPagingTool  topToolBar="myToolBar"  property="list1" title="调整人员查询结果" isFirstLoadData="false"  autoFill="false" forceNoScroll="false" 
			width="780" height="490" url="/common/pageQueryAction.do?method=query" >
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
		<odin:gridDataCol name="check" />
  		<odin:gridDataCol name="aac001" /> 
  		<odin:gridDataCol name="aae135" />
  		<odin:gridDataCol name="eac001" />   
  		<odin:gridDataCol name="aac003" />
  		<odin:gridDataCol name="aac006" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn />
  		<odin:gridColumn  header="selectall"  gridName="list1" dataIndex="check" editor="checkbox" edited="true"/>
  		<odin:gridColumn  header="人员编号" dataIndex="aac001" width="150"/>
  		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>
  		<odin:gridColumn  header="社保编号" dataIndex="eac001" width="150"/>
  		<odin:gridColumn  header="姓名" dataIndex="aac003" width="150"/>
  		<odin:gridColumn  header="出生年月" dataIndex="aac006" width="150" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
	</odin:gridJsonData>		
</odin:gridWithPagingTool>


</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

