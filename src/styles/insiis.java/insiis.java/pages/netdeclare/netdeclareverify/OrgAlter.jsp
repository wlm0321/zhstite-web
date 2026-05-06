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
 	  <odin:groupBox title="单位基本信息">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
			   <tr>
                   <odin:textEdit property="eab001" label="单位编码"/>
                   <odin:textEdit property="aaz001" label="组织ID"/>
                   <odin:textEdit property="aae006" label="单位地址"/>
			   </tr>
			   <tr>
                   <odin:select property="aab019" label="单位类型" codeType="AAB019"/>
                   <odin:select property="aab021" label="隶属关系" codeType="AAB021"/>
                   <odin:select property="aab022" label="所属行业" codeType="AAB022"/>
			   </tr>
			   <tr>
                   <odin:textEdit property="aae045" label="法人代表"/>
                   <odin:textEdit property="aae004" label="缴费专管员"/>
                   <odin:textEdit property="aae005" label="缴费专管员电话"/>
			   </tr>
		       <tr>
                   <odin:textEdit property="aae159" label="Email"/>
                   <odin:textEdit property="aae007" label="邮编"/>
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
	   document.all.eab001.value=response.data.ab04.eab001;
	   document.all.aaz001.value=response.data.ab04.aab001;
	   document.all.aae006.value=response.data.ab04.aae006;
	   document.all.aae045.value=response.data.ab04.aae045;
	   document.all.aae004.value=response.data.ab04.aae004;
	   document.all.aae005.value=response.data.ab04.aae005;
	   document.all.aae159.value=response.data.ab04.aae285;
	   document.all.aae007.value=response.data.ab04.aac047;
	   odin.setSelectValue('aab019',response.data.ab04.aab019);
	   odin.setSelectValue('aab021',response.data.ab04.aab032);
	   odin.setSelectValue('aab022',response.data.ab04.aab031);
	}
</script>
</html>

