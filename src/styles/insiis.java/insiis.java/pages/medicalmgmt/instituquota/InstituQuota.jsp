<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
 
<html>
<head>
<odin:MDParam></odin:MDParam>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定点医疗机构预留比例维护</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<script type="text/javascript" src="InstituQuota.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="保存(<U>S</U>)"  handler="doSave" iconCls="iconToolBarBtnSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>

<table width="98%" >
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		 
			   <tr>	
			   <odin:hidden property="aae001"/>
			   
			        <odin:hidden property="aaz107_1"/>
			     <odin:textEdit property="aae041_1" label="有效开始年月" maxlength="6"   size="15"/>	
	             <odin:textEdit property="aae041_2" label="至" maxlength="6"   size="15"/>	
	                 
		                   <td colspan="3">
							<table>
								<tr>
								 
									<odin:select property="aae044_1" hideTrigger="true"  onblur="oncle(this)"
										displayField="value" minChars="2" onchange="getInfo_1"
										url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
										editor="true" tpl="odin.showValueAndFilterCodeFtl" size="21"
										 label="定点机构">
									</odin:select>
									<td><a href=javascript:openQuery_1();><font size="2">高级</font></a></td>
								</tr>
							</table>
							</td>
             <td colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query1" /></td> 
         </tr>
            <tr>
               	 <odin:select property="aka101" codeType="AKA101" label="医院等级"  size="15"  ></odin:select>  
               	 <odin:select property="akb023" codeType="AKB023" label="类别"  size="15"  ></odin:select>  
               	 <odin:select property="aae100" codeType="AAE100" label="状态" value="1" size="15" ></odin:select>  
               	 <odin:select property="ekf004" codeType="EKF004" label="管理员"  size="15" ></odin:select>  
            
            </tr>
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>

<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
	</odin:toolBar>
<odin:grid property="grid1" topBarId="myToolBar1" autoFill="false" title="定点医疗机构预留比例信息" width="768" rowDbClick="doRDbClick" height="300">
<odin:gridDataModel>
  <odin:gridDataCol name="aaz274" />
  <odin:gridDataCol name="akb020" />
  <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="aae041" />
  <odin:gridDataCol name="aae042" />
  <odin:gridDataCol name="aae001" />
  <odin:gridDataCol name="akb082" />   
  <odin:gridDataCol name="akb083" />   
  <odin:gridDataCol name="aaz107"   isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="序号" dataIndex="aaz274" width="100"/>
  <odin:gridColumn  header="医院编号" dataIndex="akb020" width="100"/>
  <odin:gridColumn  header="医院名称" dataIndex="aae044" width="180"/>
    <odin:gridColumn  header="生效时间" dataIndex="aae041" width="100"/>
    <odin:gridColumn  header="失效时间" dataIndex="aae042" width="100"/>
   <odin:gridColumn  header="年度" dataIndex="aae001" hidden="true" width="100"/>
  <odin:gridColumn  header="预留比例"  dataIndex="akb082" width="100"/>
    <odin:gridColumn  header="最高留存额度"  dataIndex="akb083" width="100"/>  
  <odin:gridColumn  header=" " dataIndex="aaz107" width="100" hidden="true"  isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['','','','']
</odin:griddata>		
</odin:grid>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/instituquota/SaveAction.do?method=save" method="post">

<table width="98%" >
<tr><td>
<odin:groupBox title="医院预留比例信息">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>
      <odin:hidden property="aaz107"/>
      <odin:hidden property="aaz274"/>
     <td colspan="3">
							<table>
								<tr>
								 
									<odin:select property="aae044" hideTrigger="true"
										displayField="value" minChars="2" onchange="getInfo"
										url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
										editor="true" tpl="odin.showValueAndFilterCodeFtl" size="21"
										 label="定点机构">
									</odin:select>
									<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
								</tr>
							</table>
							</td> 
	 <odin:textEdit property="aae041" label="生效时间" maxlength="6" required="true" size="15"/>	
	 <odin:textEdit property="aae042" label="失效时间" maxlength="6" required="true" onblur="chang()" size="15"/>	
     <odin:textEdit property="akb082" label="预留比例" size="12"  required="true"/>
   </tr>
   <tr>
	 <odin:textEdit property="akb083" label="最高留存额度"/>	
	 
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>

<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    
   
   </tr>
</table>   
</odin:form>
</odin:base>
</body>
</html>
<script>
Ext.onReady(function(){
	   
	   var date=SysParam.sysdate;   
	    document.all.aae041_1.value=date.format('Ym');
	    document.all.aae041_2.value=date.format('Ym');
	   
	   
	});
function oncle(obj){
 
if(obj.value==""){
document.all.aaz107_1.value=""; 
odin.setSelectValue("aae044_1","");



  }
}	
function chang(){
if(document.all.aae041.value>document.all.aae042.value){
alert("结算时间不能大于开始时间");
document.all.aae042.value="";
return;
}
}
</script>
<odin:sysParam/>
<tags:SysParam/>

