<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<script type="text/javascript" src="getNetDeclareAlterInfoStub.js"></script>
</head>
<body>
 	  <odin:groupBox title="人员基本信息">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
			   <tr>
                   <odin:textEdit property="aae005" label="联系电话"/>
                   <odin:textEdit property="aae007" label="&nbsp;&nbsp;邮编"/>
			   </tr>
			   <tr>
			       <odin:textEdit property="aae006" label="地址" colspan="4" size=""/>
			   </tr>		   			   			   
		    </table>	
	   </odin:groupBox>     
</body>
<script>
	Ext.onReady(function(){
	   var cae001=window.parent.cae001.value;
	   var cae002=window.parent.cae002.value;
       getNetDeclareAlterInfo(cae001,cae002,getNetDeclareAlterInfoSuccess,null,true,true);
	});
	function getNetDeclareAlterInfoSuccess(response){
	   document.all.aae005.value=response.data.ac20.aae005;
	   document.all.aae006.value=response.data.ac20.aae006;
	   document.all.aae007.value=response.data.ac20.aae007;
	}
</script>
</html>

