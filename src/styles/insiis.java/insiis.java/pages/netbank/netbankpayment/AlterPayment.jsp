<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>支付信息</title>
<odin:head/>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<table width="98%" align="center">
	<tr>
		<td>
			<odin:groupBox title="支付信息" >
			   <table width="100%"  cellpadding="0" cellspacing="0" >
			   <odin:tabLayOut/>
			   		<tr> 
						<odin:textEdit property="ead001" label="财务应征应付ID" readonly="true"/>	
			  			<odin:select property="aaa121" label="业务类型" readonly="true" codeType="aaa121" />
						<odin:textEdit property="ead014" label="社保帐户ID" readonly="true" />
			 		</tr>
					<tr> 
			    		<odin:textEdit property="aae008" label="开户银行" readonly="true" />
						<odin:textEdit property="aae010" label="支付帐号" readonly="true" />
			    		<odin:textEdit property="aae009" label="帐户名称" readonly="true" />
			    	</tr>
			   </table>
			</odin:groupBox>
		</td>
	</tr>
	<tr>
		<td>
			<odin:groupBox title="修改信息" >
			   <table width="100%"  cellpadding="0" cellspacing="0" >
			   <odin:tabLayOut/>
			   		<tr> 
			   			<odin:select property="eaz122" label="对公对私标志" codeType="eaz122" />
						<odin:select property="eae055" label="所在省" codeType="eae055" onchange="eae055Change" />
		   				<odin:select property="eae056" label="所在市" codeType="eae056" />
			 		</tr>
			   </table>
			</odin:groupBox>
		</td>
	</tr>
	<tr>
		<td align="center">
			<table>
   				<tr>
    				<td width="60"><odin:button text="&nbsp;&nbsp;确定&nbsp;&nbsp;" handler="yes"/></td>
    				<td width="60"><odin:button text="&nbsp;&nbsp;取消&nbsp;&nbsp;" handler="no"/></td>
  				</tr>
  			</table>
  		</td>
  	</tr>
</table>						

<script>
	Ext.onReady(function(){
		var oweData = window.dialogArguments;
		document.all.ead001.value=oweData.ead001;
		odin.setSelectValue("aaa121",oweData.aaa121);
		document.all.ead014.value=oweData.ead014;
		document.all.aae008.value=oweData.aae008;
		document.all.aae010.value=oweData.aae010;
		document.all.aae009.value=oweData.aae009;
		odin.setSelectValue("eaz122",oweData.eaz122);
		odin.setSelectValue("eae055",oweData.eae055);
		eae055Change();
		odin.setSelectValue("eae056",oweData.eae056);
	});
	
	function eae055Change(){	
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('eae056','EAE056',null,filter);
		odin.setSelectValue("eae056","");
	}
	
	function yes(){
		var eaz122 = document.all.eaz122.value;
		if(eaz122==null||eaz122==""){
  			alert("“对公对私标志”不能为空！");
  			return;
  		}
		var eae055 = document.all.eae055.value;
		if(eae055==null||eae055==""){
  			alert("“所在省”不能为空！");
  			return;
  		}
		var eae056 = document.all.eae056.value;
		if(eae056==null||eae056==""){
  			alert("“所在市”不能为空！");
  			return;
  		}
  		
  		var dto = {};
  		dto.eaz122 = eaz122;
		dto.eae055 = eae055;
		dto.eae056 = eae056;
  		
		window.returnValue=dto;
		window.close();
	}
	
	function no(){
		window.returnValue=null;
		window.close();
	}
	
</script>   
   
</odin:base>
</body>
</html>

