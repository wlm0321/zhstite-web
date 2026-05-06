<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>

<script type="text/javascript" src="setNetDeclareStateStub.js"></script>
<body>
 	  <odin:groupBox title="业务信息">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
			   <tr>
                   <odin:textEdit property="cae009" label="不审核原因" size="60"/>
			   </tr>
		    </table>	
	   </odin:groupBox> 
  	   <table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
		   <tr>
		       <td width="20%"></td>
		       <td><odin:button text="确定"  handler="setNetDeclareStates"/></td>
		       <td><odin:button text="取消"  handler="cancel"/></td>
		       <td width="20%"></td>
		   </tr>
      </table>	    
</body>
<script type="text/javascript">
	function setNetDeclareStates(){
	    var cae001=window.parent.cae001.value;
	    var cae009=document.all.cae009.value;
		setNetDeclareState(cae001,"42",cae009,setNetDeclareStateSuccess,null,true,true);
	}
	function cancel(){
	    parent.odin.ext.getCmp('impWin').hide();
	}
	function setNetDeclareStateSuccess(){
        odin.alert("勾除成功",doOther2);
	}
	function doOther2(){
	    window.parent.doOther();
	    cancel();
	}
</script>
</html>

