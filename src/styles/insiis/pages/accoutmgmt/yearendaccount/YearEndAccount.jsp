<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="saveStub.js"></script>
<script type="text/javascript" src="yearendaccount.js"></script>
<body>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="年度结转(<u>J</u>)" handler="compute" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/accoutmgmt/yearendaccount/SaveAction.do?method=save">
<table width="100%" >     
<tr>
	<td>
		<odin:groupBox title="结转年月"> 
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <odin:dateEdit  property="aae002"  label="年月" format="Ym"  required="true"/>	     
			   </tr>
		  </table>
		</odin:groupBox> 
	</td>
  </tr>
<tr>
	<td>
		<odin:groupBox title="在职结息险种"> 
		  <table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <td width="33%"><input type="checkbox" name="old10" onclick="changeCheckBox1()"/><font size="2">企业养老</font></td>
			     <td width="33%"><input type="checkbox" name="old11" onclick="changeCheckBox2()"/><font size="2">机关养老</font></td>
			     <td><input type="checkbox" name="old12" onclick="changeCheckBox3()"/><font size="2">城乡居民养老</font></td>  
			   </tr>
			   <tr>
			     <td><input type="checkbox" name="old13" onclick="changeCheckBox4()"/><font size="2">被征地养老</font></td>
			     <td><input type="checkbox" name="old14" onclick="changeCheckBox5()"/><font size="2">农村养老</font></td>
			     <td><input type="checkbox" name="old15" onclick="changeCheckBox6()"/><font size="2">土地流转养老</font></td>  
			   </tr>			   
		  </table>
		</odin:groupBox> 
	</td>
  </tr>
  <tr>
	<td>
		<odin:groupBox title="退休结息险种"> 
		  <table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			     <td width="33%"><input type="checkbox" name="old10_r" onclick="changeCheckBox7()"/><font size="2">企业养老</font></td>
			     <td width="33%"><input type="checkbox" name="old11_r" onclick="changeCheckBox8()"/><font size="2">机关养老</font></td>
			     <td><input type="checkbox" name="old12_r" onclick="changeCheckBox9()"/><font size="2">城乡居民养老</font></td>  
			   </tr>
			   <tr>
			     <td><input type="checkbox" name="old13_r" onclick="changeCheckBox10()"/><font size="2">被征地养老</font></td>
			     <td><input type="checkbox" name="old14_r" onclick="changeCheckBox11()"/><font size="2">农村养老</font></td>
			     <td><input type="checkbox" name="old15_r" onclick="changeCheckBox12()"/><font size="2">土地流转养老</font></td>  
			   </tr>			   
		  </table>
		</odin:groupBox> 
	</td>
  </tr>  
</table>  
<table width="100%" >
<tr>
  <odin:hidden property="old10_v"/>
  <odin:hidden property="old11_v"/>
  <odin:hidden property="old12_v"/>
  <odin:hidden property="old13_v"/>
  <odin:hidden property="old14_v"/>
  <odin:hidden property="old15_v"/>
</tr>  
<tr>
  <odin:hidden property="old10_rv"/>
  <odin:hidden property="old11_rv"/>
  <odin:hidden property="old12_rv"/>
  <odin:hidden property="old13_rv"/>
  <odin:hidden property="old14_rv"/>
  <odin:hidden property="old15_rv"/>
</tr>  
</table> 
</odin:form>
<script type="text/javascript">
   Ext.onReady(function(){
      var date=new Date();
      document.all.aae002.value=date.format('Ym');
   });
</script> 
</body>
</html>

