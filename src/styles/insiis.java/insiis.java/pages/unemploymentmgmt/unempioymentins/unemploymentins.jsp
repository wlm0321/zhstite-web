<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">

<title>增加失业原因变更模块</title>

<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="unempolymentins.js"></script>
<script type="text/javascript" src="shuxingDaoStub.js"></script>
<script type="text/javascript" src="checkCanInsStub.js"></script>
<script type="text/javascript" src="calcTotalMonthsInsStub.js"></script>
<script type="text/javascript" src="retrieveOweInsStub.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected ="Select" />
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/unempolymentins/SaveAction.do?method=save" method="post">


<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:hidden property="aac001"/>
<odin:hidden property="aac004" />
<odin:hidden property="aac003" />
<odin:hidden property="aae135" />
<odin:hidden property="aac006" />
<odin:hidden property="retireYM" />
<odin:hidden property="aae145"/>
<odin:hidden property="eje002" />
<odin:hidden property="aae007" />
<odin:hidden property="ejc015" />
<odin:hidden property="aaz308" />
<odin:hidden property="ajc093" />
<table width="100%"> 
<tr>
  <td>
	  <odin:groupBox title="增加失业原因变更模块" width="750">
	  <table align="center">  
	   <odin:tabLayOut/> 
        
        
           <tr>		
 			<odin:dateEdit property="ajc090" label="缴费终止年月" required="true"  format="Y-m" onchange="doChangeDate(this)"/> 
 			<odin:select   property="aae160" required="true" codeType="aae160" label="失业原因"  />  		     
        </tr>      
          

              	
	   </table>
	   </odin:groupBox>
	</td>
</tr>	
 </table>
</odin:form>
</odin:base>
</body>
<tags:SysCalControl/>

