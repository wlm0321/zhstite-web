<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>登记审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<script type="text/javascript" src="check.js"></script>
<script type="text/javascript" src="getUnCheckStub.js"></script>
<script type="text/javascript" src="checkStub.js"></script>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/resourcesregister/CheckAction.do?method=check" method="post">


<odin:hidden property="aaz308"/>
<odin:hidden property="bh1"/>
<odin:hidden property="bh2"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aae016"/>
<table width="100%">
	   <odin:tabLayOut />
	   <tr>  
	     <odin:textEdit  property="aac003" label="姓名" maxlength="18" readonly="true"/> 
		 <odin:select property="aac004" label="性别" codeType="AAC004" readonly="true"/>
	     <odin:select property="aac005" label="民族" codeType="AAC005"readonly="true"/>
		</tr>
		<tr>  
	     <odin:textEdit property="aac002" label="身份证" readonly="true" /> 
		 <odin:textEdit property="hh" label="户号"readonly="true" />
		</tr>

	   <tr>		     
		 <odin:select property="aab301" label="所属行政区代码" codeType="AAB301" readonly="true" />
		 <odin:select property="eab009" label="所属镇/街道" codeType="EAB009"readonly="true" />
		 <odin:select property="eab030" label="所属社区/村" codeType="EAB030" readonly="true"/>   
	   </tr>
	    <tr>  
		 <odin:textEdit property="aac010" label="街/路/巷/门牌号"readonly="true" size="80" colspan="4"/>			
		</tr> 
	   	<tr>  
		 <odin:textEdit property="aae006" label="常住地址" size="80" readonly="true"colspan="4"/>			
		</tr>				 
		<tr>  
		 <odin:textEdit property="aac006" label="出生日期" readonly="true"/>
		 <odin:textEdit  property="aae005" label="固定电话"  readonly="true"/>
		 <odin:textEdit  property="eac101" label="手机"readonly="true" />
		</tr>  
		<tr>  
	     <odin:select property="aac009" label="户籍类型" codeType="AAC009"readonly="true"/> 
	      <odin:textEdit property="aca111" label="职业（工种）名称" readonly="true"/>
	      <odin:textEdit property="aca112" label="专业技术名称" readonly="true" />
		 
		</tr> 
	     <tr>  
	       <odin:select property="aac011" label="文化程度" codeType="AAC011"readonly="true"/>
	       <odin:select property="aac015" label="国家职业资格等级" codeType="AAC015"readonly="true"/>
	        <odin:select property="aac014" label="专业技术职务" codeType="AAC014" readonly="true"/>
	    </tr>		     		   
    <tr>  
     <odin:select  property="adc111" label="就业类型" codeType="ADC111" readonly="true"/> 
	 <odin:select property="aac012" label="人员身份" codeType="AAC012" readonly="true"/>
	  <odin:select property="aab019" label="单位类型" codeType="AAB019" readonly="true"/>
	</tr>
	<tr>
	 <odin:textEdit property="aab004" label="工作单位全称：" size="70" colspan="4" readonly="true" />
	 <odin:select   property="bccb06" label="就业地区" codeType="BCCB06"readonly="true" readonly="true"/> 
	</tr>
	<tr>
	 <odin:select property="acc002" label="合同类型" maxlength="50" readonly="true" codeType="ACC002"readonly="true" />
     <odin:textEdit property="bcc03z" label="就业期限（开始）"  readonly="true"/>
     <odin:select property="aab022" label="从事行业" codeType="AAB022" maxlength="50" readonly="true"/>
	</tr>
	<tr>  
     <odin:select  property="wdwjy" label="无单位" maxlength="18" codeType="WDWJY" readonly="true" /> 
	</tr>
	<tr>  
	  <td colspan="6" align="center">
	   <odin:groupBox title="自主创业">
	     <table  border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	     <tr>
	     <odin:textEdit  property="bc0322" label="经营时间" readonly="true"/> 
	     <odin:textEdit  property="bc0319" label="经营项目" readonly="true" /> 
	      <odin:textEdit  property="aae006_jy" label="经营地址" readonly="true"/> 
	       </tr>
	      </table>
	   </odin:groupBox>
	   </td>
	</tr>
	</table>
	<odin:groupBox title="自谋职业，灵活就业" >
  	 	 <table align="center" width="100%"  cellpadding="0" cellspacing="0" id="zmzy" style="display:none">
		     <tr>
			     <odin:select  property="aac048" label="就业形式" codeType="AAC048" editor="false"/> 
		      </tr>
      	 </table>
  	 </odin:groupBox>
	<odin:groupBox title="未就业">
	<table>
	<tr>
	<odin:select  property="ajc093" label="未就业原因" codeType="AJC093"  readonly="true"/>
     <odin:select property="syflag" label="是否失业登记" codeType="SYFLAG" readonly="true"/>
	</tr>
	<tr>
		
		<odin:textEdit property="aae044" label="失业登记时间" readonly="true" />
		<odin:select property="adc310" label="失业人员类别" codeType="ADC310"readonly="true"/>
		<odin:select property="aae100" label="失业认定情况" codeType="SYRDQK" readonly="true" />
	</tr>
	<tr>
		
		<odin:textEdit property="bc0933" label="失业认定时间" readonly="true" />
		<odin:select property="bae022" label="失业证件类型" codeType="BAE022"readonly="true" />
		<odin:textEdit property="acc06j" label="失业发证时间" readonly="true" />
	</tr>
	</table>
	</odin:groupBox>
	<table>
    <tr>  
     <odin:select  property="ylcbqk" label="养老保险" codeType="YLCBQK" readonly="true"/> 
     <odin:select  property="ybcbqk" label="医疗保险" codeType="YBCBQK" readonly="true" /> 
     <odin:select  property="shcbqk" label="失业保险" codeType="SHCBQK" readonly="true"/> 
	</tr>
	<tr>  
     
	 <odin:select  property="gscbqk" label="工伤保险" codeType="GSCBQK" readonly="true"/>
	 <odin:select  property="sycbqk" label="生育保险" codeType="SYCBQK" readonly="true"/>
	 <odin:select  property="wcbyy" label="未参保原因" codeType="WCBYY" readonly="true"/> 	
	</tr>
	<tr>  
     
     <odin:textEdit property="aae013" label="备注" size="70" colspan="4" readonly="true" />
     <TD><odin:button text="审核通过"  handler="checkSave"/></TD>
     <TD><odin:button text="不通过"  handler="rejectSave"/></TD>
     <TD><odin:button text="取消"  handler="cancel"/></TD>
	</tr>
	<tr>   
     <odin:textEdit property="dcdj" label="" size="70" colspan="4" readonly="true"/>
     <odin:hidden property="sqmcbdc"/>
	</tr>
</table>
</odin:form>
<script>
Ext.onReady(function()
				{
					MDParam=window.dialogArguments;
					document.all.aac002.value='<%=request.getParameter("aac002")%>';
					var aac002=document.all.aac002.value;
					getUnCheck(aac002,getUnCheckSucc,null);					
				}
			)
</script>
</odin:base>
</body>
</html>

