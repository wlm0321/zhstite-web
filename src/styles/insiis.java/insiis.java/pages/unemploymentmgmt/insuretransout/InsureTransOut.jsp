<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业参保关系转出</title>
<script type="text/javascript" src="InsureTransOut.js"></script>
<script type="text/javascript" src="retriveInfoStub.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected ="retrivePersonInfo" />
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/insuretransout/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  isLast="true"  handler="save" iconCls="iconToolBarBtnSave"/>	
</odin:toolBar>  

<odin:hidden property ="aac001"/>
<table  border="0" align="center" width="100%"  cellpadding="0" cellspacing="0" >	
<tr><td>		
		<odin:groupBox title="待遇核定信息">
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">						
			  <odin:tabLayOut/>
			   <tr>
			   	<tags:BasicCorpInfoSimple  dispWidth="238" required="true"/>
			   	<odin:select property="eac071" label="转移类型" codeType="eac071" filter="aaa102 in('2','3')" value ="2" required= "true" />
			   </tr>			  			          			             
          </table> 
      </odin:groupBox>  
		</td>
		</tr>
<tr><td>		
		<odin:groupBox title="转入核定信息">
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">			
			
			   <tr>					  
				 <odin:numberEdit property="ejc002" label="转移月数" decimalPrecision="0"/>
				 <odin:dateEdit property="aae033" label="缴费截至年月" format="Ym"/>
			   </tr>			          			             
			   <tr>
			   	 <odin:textEdit property="aae013" label="备注"   colspan="6" width="579"/>
			   </tr>
          </table> 
      </odin:groupBox>  
		</td>
		</tr>
<tr><td>		
		<odin:groupBox title="对方社会保险机构信息">
		<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">			
			
			   <tr>	
			     <odin:textEdit property="aac077" label="保险机构名称"  /> 				  			 	      		 				
			     <odin:textEdit property="aac076" label="对方单位" />
			    </tr> 			          			             
          </table> 
      </odin:groupBox>  
		</td>
		</tr>		
		</table>

</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

