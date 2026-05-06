<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%> 


<html>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<script type="text/javascript" src="doaaz289Stub.js"></script>
<script type="text/javascript" src="medicalretirebenefit.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休待遇暂停</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>



<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
 <br><br>
<tags:BasicEmpInfo  onPersonSelected="canBenefitPause"/>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medicalretirebenefit/SaveAction.do?method=save" method="post">

<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="医疗退休待遇信息" >
		   <table width="100%"  cellpadding="0" cellspacing="0" >
		   <odin:tabLayOut/>
		   <tr> 
		   		<tags:BasicCorpInfoSimple selectSuccess="doChange"/>
				<odin:select property="ekc009" label="原医疗人员类别" readonly="true" codeType="akc021"    />
		   </tr>
		   <tr> 	
		    	<odin:dateEdit property="aic162s" label="离退休日期" readonly="true"  required="true" onchange="aic162sChange(this)"/>
		     
		    	<odin:numberEdit property="eae007" label="享受开始时间" readonly="true"   required="true" />
 		   </tr>
		   <tr>
		   		<td colspan="2"><table><tr>
	   			<odin:textEdit property="ekc002y" label="医保缴费年限" width="65" readonly="true"  required="true" onchange="ekc002Change()"/>
	   			<odin:textEdit property="ekc002m" label="&nbsp年" width="50" readonly="true"  onchange="ekc002Change()"/><td style="font:12px">月</td> 
	   			</tr></table></td>   
		   		<odin:textEdit property="aae013" label="备注" readonly="true" colspan="4" width="415" />
		   </tr>
		   <tr>
	 		   </tr>
		   </table>
		</odin:groupBox>
		<odin:hidden property="aac001"/>
    	<odin:hidden property="ekc002"/>
    	<odin:hidden property="aac004"/>
			<odin:hidden property="flag"/>
	</td>
</tr>
 <odin:gridSelectColJs name="eac070" codeType="eac070"></odin:gridSelectColJs>
 <odin:gridSelectColJs name="aac008" codeType="AAC008"></odin:gridSelectColJs> 
 <table width="98%" >     
	<tr>
		<td valign="top" align="left" width="50%">
	
<odin:editgrid property="grid1"   topBarId="myToolBar1"       title="参保信息"   width="355" height="300"    autoFill="false"  pageSize="20" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
	<odin:gridJsonDataModel>
  <odin:gridDataCol name="aac001" />
    <odin:gridDataCol name="aac008" />
    <odin:gridDataCol name="aaz289" />
   <odin:gridDataCol name="eac070" />
         
 <odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
 
   <odin:gridColumn  header="编码" dataIndex="aac001"  edited="true"  hidden="true" width="70"  />
    <odin:gridColumn  header="在保规则" dataIndex="aaz289"    hidden="true"     width="70"  />
    <odin:gridColumn  header="在保规则" dataIndex="aaa044"     width="160"    />
      
    <odin:gridColumn  header="待遇享受状态" dataIndex="aac008"   codeType="aac008"  editor="select"   width="70"  />
  
     <odin:gridColumn  header="参保状态" dataIndex="eac070"    codeType="eac070" editor="select"  width="70"  />
 
    <odin:gridColumn  header="备注" dataIndex="aae013" editor="text"  hidden="true"   width="100"   isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
			{data:[]}
</odin:gridJsonData>			   
</odin:editgrid>
 	</td>
 		<td valign="top" align="right" width="50%">
	
<odin:editgrid property="grid2"   topBarId="myToolBar1"       title="参保信息"   width="355" height="300"      autoFill="false"  pageSize="20" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
	<odin:gridJsonDataModel>
	  <odin:gridDataCol name="check"/>
	
  <odin:gridDataCol name="aac001" />
    <odin:gridDataCol name="aac008" />
     <odin:gridDataCol name="aae140" />
    <odin:gridDataCol name="aaa044" />
      <odin:gridDataCol name="aaz289" />
   <odin:gridDataCol name="eac070" />
  
 <odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridColumn    header="选择" gridName="grid2" editor="checkbox"  dataIndex="check"   edited="true"   checkBoxClick="checkBoxClick" />
 
   <odin:gridColumn  header="编码" dataIndex="aac001"  edited="true"   width="70"  />
    <odin:gridColumn  header="在保规则" dataIndex="aaz289"       width="70"  />
    <odin:gridColumn  header="退休规则" dataIndex="aaa044"     width="160"  />
   <odin:gridColumn  header="11" dataIndex="aae140"      width="160"   hidden="true"  />
    <odin:gridColumn  header="待遇享受状态" dataIndex="aac008"  hidden="true"  codeType="aac008"  editor="select"   width="70"  />
  
     <odin:gridColumn  header="参保状态" dataIndex="eac070"   hidden="true"    codeType="eac070" editor="select"  width="70"  />
 
    <odin:gridColumn  header="备注" dataIndex="aae013" editor="text" width="100"  hidden="true"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
			{data:[]}
</odin:gridJsonData>			
</odin:editgrid>
 	</td>
		</tr>
		</table>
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
<tags:SysCalControl/>

