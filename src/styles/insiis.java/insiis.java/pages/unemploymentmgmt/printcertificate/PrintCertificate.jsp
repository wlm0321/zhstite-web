<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>
<script type="text/javascript" src="PrintCertificate.js"></script>
<script type="text/javascript" src="retriveAac001Stub.js"></script>
<script type="text/javascript" src="findpersonStub.js"></script>
<script type="text/javascript" src="findaac003SuccStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="打印(<U>S</U>)" handler="println" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
 <br><table><tr><td height="8"></td></tr></table>
<table>
	<tr> 
		<odin:textEdit property="search" label="失业证号" onchange="retrivePersonInfo()"></odin:textEdit>
	</tr>
</table>  
<tags:BasicEmpInfo  onPersonSelected="retrieveArchiveInfo"/>
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/printcertificate/SaveAction.do?method=save" method="post">

<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">	
<tr>
	<td>
		<odin:groupBox title="操作"> 
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">			
			   <tr>
			   	<odin:dateEdit property="eae007" format="Y-m" label="领取开始年月"  onchange="doChangeDate(this)"/>		
				 <odin:dateEdit property="eae008" format="Y-m" label="领取终止年月"  onchange="doChangeDate(this)"/>	
  				 <odin:textEdit property="ajc097" label="核定月数" />		   
			   </tr>
			   <tr>
			      <odin:numberEdit property="ajc059" label="剩余月数"/>
			      <odin:numberEdit property="aaa222" label="已领月数"/>
			       <odin:textEdit property="ejc007" label="录用时间" />		  	
			   </tr>
			   
			   <tr>
				   <odin:select property="eab036" label="所属镇/街道" codeType="EAB036"/>		  	 
			  	  <odin:textEdit property="aab004" label="人员去向" />
			  	  <odin:textEdit property="aae013" label="备注" />
			   </tr>			          			             
        </table> 
      	</odin:groupBox>            
	</td>
</tr>
<odin:hidden property="aac004" />
<odin:hidden property="aac001_1" />
<odin:hidden property="aac003" />
<odin:hidden property="ejc001" />
</table>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

