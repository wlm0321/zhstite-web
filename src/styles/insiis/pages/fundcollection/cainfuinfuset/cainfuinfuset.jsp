<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>市本级城乡居民大病保险基金投保资金结算</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="cainfuinfuset.js"></script>
<script type="text/javascript" src="getInfoStub.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/fundcollection/cainfuinfuset/SaveAction.do?method=save" method="post">
<odin:groupBox title="条件">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	   <tr>
	     <odin:numberEdit property="aae001" label="年度" required="true" onchange="search()"/>
	     <odin:select property="flag" label="预拨标志"  data="['0','否'],['1','是']" required="true" />  
	 </tr> 	
	 
	 <tr>
	     <odin:numberEdit property="eab081" label="征收人数"   onchange="computer()"     />  
	     <odin:numberEdit property="eab082" label="嘉兴学院人数"   onchange="computer()"  /> 
	     <odin:numberEdit property="eab083" label="退费人数"     /> 
	 </tr>	
	 <tr>
	     <odin:numberEdit property="eab084" label="标准"      /> 
	 	 <odin:numberEdit property="eab085" label="预拨金额"  onchange="computer()" /> 
	 	 <odin:numberEdit property="eab086" label="余额"    /> 
	 </tr>   
	</table>
</odin:groupBox>	

</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 



