<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>基本医疗体检发放统计</title>
<odin:head/>
</head>  
<tags:SysParam/>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="medtijiancal.js"></script>
<script type="text/javascript" src="queryByYearStub.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>   
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	 <odin:buttonForToolBar  text="打印(<U>Q</U>)"  handler="allprint" iconCls="iconToolBarBtnSave"/>
   
	<odin:fill/>
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="onSave" iconCls=""/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medtijiancal/SaveAction.do?method=save">
<table width="98%" >
<tr><td>
<odin:groupBox title="查询信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>		        
    <odin:textEdit property="eke054" label="年度" required="true" />
     <odin:select  property="eke084" label="发放方式"  value='1'  codeType="eke084"  filter=" aaa102   in ('1')"  />
 <td ><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
	 <odin:hidden property="aaz107" />
	 <odin:hidden property="akb020" />
   </tr>
   <tr>
   <tags:BasicPeopleInfoSimple inputWidth="160"/>
   <odin:select property="akc021" label="人员类别"   codeType="akc021"  filter=" aaa102  like '4%'   "   size="21" /> 
   </tr>
   <odin:hidden property="aac003" />
   <odin:hidden property="aae135" />
</table>
</odin:groupBox> 
</td>
</tr>
</table>
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	 	<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar> 
 
</odin:toolBar>
<odin:hidden property="flag" />
<odin:gridSelectColJs name="akc021" codeType="akc021"/>
<odin:gridSelectColJs name="eke084" codeType="eke084"/>
<odin:gridSelectColJs name="eaz002" codeType="eaz002"/>  
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
				<odin:buttonForToolBar text="导出" handler="expPersonInfo" isLast="true"></odin:buttonForToolBar> 				

</odin:toolBar>  
<odin:editgrid property="grid1" autoFill="false"  topBarId="myToolBar"  pageSize="500"   title="直管医疗体检信息" width="778" height="500" beforeedit="doChange" 
bbarId="pagetoolbar" isFirstLoadData="true" url="/common/pageQueryAction.do?method=query" >
<odin:gridJsonDataModel>    
   <odin:gridDataCol name="check"/>      
   <odin:gridDataCol name="eac001"/>
   <odin:gridDataCol name="aac003"/>
   <odin:gridDataCol name="aab004"/>
   <odin:gridDataCol name="akc021"/>
   <odin:gridDataCol name="eke083" type="float"/>
   <odin:gridDataCol name="eke084" />
   <odin:gridDataCol name="aaz308" />
   <odin:gridDataCol name="eaz002" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" dataIndex="check"   
    gridName="grid1" editor="checkbox"  edited="true"/>
  <odin:gridColumn  header="社保编码" dataIndex="eac001"  edited="true" editor="text"  width="100"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003"  width="100"/>
  <odin:gridColumn  header="单位" dataIndex="aab004"  width="100"/>
  <odin:gridColumn  header="档次" dataIndex="akc021"  editor="select" edited="false" width="105"/>
  <odin:gridColumn  header="应发体检费" dataIndex="eke083" edited="true" editor="number" width="100"/>
  <odin:gridColumn  header="发放方式" dataIndex="eke084" editor="select" edited="false" width="120"/>
  <odin:gridColumn  header="人员ID" dataIndex="aaz308"  hidden="true" />
  <odin:gridColumn  header="审核状态" dataIndex="eaz002" hidden="true" editor="select" edited="false" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData> 
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:editgrid>
<table width="98%">
<tr><td>
<odin:groupBox title="应发信息">
  <table >
	<tr>		        
      <odin:textEdit property="count" label="应发总人数" readonly="true"/>
	  <odin:textEdit property="sum" label="应发总金额" readonly="true"/>
  	</tr>
   
  </table>
</odin:groupBox>
</td></tr>
</table>
</odin:form>
<script>
Ext.onReady(function(){

	var date=SysParam.sysdate;
  
  document.all.eke054.value=date.format('Y');
	});
</script>
</odin:base>
</body>
</html>

