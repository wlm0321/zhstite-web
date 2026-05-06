<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<script type="text/javascript" src="register.js"></script>
<script type="text/javascript" src="getBassicMessStub.js"></script>
<script type="text/javascript" src="getChangeMessStub.js"></script>
<script type="text/javascript" src="queryAreaStub.js"></script>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/resourcesregister/SaveAction.do?method=save" method="post">
<odin:hidden property="bh1"/>
<odin:hidden property="bh2"/>
<odin:hidden property="aac001"/>
<odin:hidden property="djbj"/>
<table width="100%">

	   <odin:tabLayOut />
	   <tr>  
	     <odin:textEdit  property="aac003" label="姓名" maxlength="18" /> 
		 <odin:select property="aac004" label="性别" codeType="AAC004" maxlength="50"/>
	     <odin:select property="aac005" label="民族" codeType="AAC005"    />
		</tr>
		<tr>  
	     <odin:textEdit property="aac002" label="身份证"  /> 
		 <odin:textEdit property="hh" label="户号" />
		</tr>

	   <tr>		     
		 <odin:select property="aab301" label="所属行政区代码" codeType="AAB301" onchange="changeEab009"   />
		 <odin:select property="eab009" label="所属镇/街道" codeType="EAB009" onchange="changeEab030"  />
		 <odin:select property="eab030" label="所属社区/村" codeType="EAB030"   />   
	   </tr>
	   <tr>  
		 <odin:textEdit property="aac010" label="街/路/巷/门牌号" size="80" colspan="4"/><td><odin:button text="同户籍地址"  handler="sameAddr"/></td>
		</tr> 
	   	<tr>  
		 <odin:textEdit property="aae006" label="常住地址" size="80" colspan="4" />			
		</tr> 				 
		<tr>  
		 <odin:textEdit property="aac006_str" label="出生日期" onchange="setAac006()"/>
		 <odin:hidden property="aac006"/>
		 <td colspan="2" align="center">
		 	<table>
		 	<tr>
				 <odin:textEdit  property="aae005_1" label="固定电话" size="5" onchange="IsTel_1()"/>
			 	 <odin:numberEdit  property="aae005_2" label="-" size="15" onchange="IsTel_2()"/>
			  	 <odin:hidden property="aae005"/>
			   </tr>
		   </table>
		  </td>
		 <odin:numberEdit  property="eac101" label="手机" onchange="mobNumChange()" />
		</tr>  
		<tr>  
	     <odin:select property="aac009" label="户籍类型" codeType="AAC009"  /> 
	      <odin:textEdit property="aca111" label="职业（工种）名称" />
	      <odin:textEdit property="aca112" label="专业技术名称"/>
		 
		</tr> 
	     <tr>  
	       <odin:select property="aac011" label="文化程度" codeType="AAC011"  />
	       <odin:select property="aac015" label="国家职业资格等级" codeType="AAC015"    />
	        <odin:select property="aac014" label="专业技术职务" codeType="AAC014"    />
	    </tr>		     		   
    <tr>  
     <odin:select  property="adc111" label="就业类型" codeType="ADC111" onchange="adc111change"   /> 
	 <odin:select property="aac012" label="人员身份" codeType="AAC012"    />
	  <odin:select property="aab019" label="单位类型" codeType="AAB019" />
	</tr>
	<tr>
	 <odin:textEdit property="aab004" label="工作单位全称："required="false" size="70" colspan="4"/>
	 <odin:select   property="bccb06" label="就业地区" codeType="BCCB06"  /> 
	</tr>
	<tr>
	 <odin:select property="acc002" label="合同类型" maxlength="50" codeType="ACC002"   />
     <odin:numberEdit property="bcc03z" label="就业期限（开始）" maxlength="8"/>
     <odin:select property="aab022" label="从事行业" codeType="AAB022" maxlength="50"   />
	</tr>	
		<tr>  
			<td></td>
			<td>
			<table id="wdwxx" style="display:''">
				<tr>
			     	<odin:select  property="wdwjy" label="无单位" maxlength="18" codeType="WDWJY"   onchange="changeDw"/> 
		     	</tr>
	     	</table>
	     	</td>
		</tr>
	<tr> 
       <td colspan="6" align="center">
	   <odin:groupBox title="自主创业" >
	     <table align="center" width="100%"  cellpadding="0" cellspacing="0" id="zzcy" style="display:none">
	     <tr>
		     <odin:numberEdit  property="bc0322" label="经营时间"maxlength="8" /> 
		     <odin:textEdit  property="bc0319" label="经营项目" /> 
		      <odin:textEdit  property="aae006_jy" label="经营地址" /> 
	      </tr>
	      </table>
	   </odin:groupBox>
	   </td>
	</tr>
	</table>
  	 <odin:groupBox title="自谋职业，灵活就业" >
  	 	 <table align="center" width="100%"  cellpadding="0" cellspacing="0" id="zmzy" style="display:none">
		     <tr>
			     <odin:select  property="aac048" label="就业形式" codeType="AAC048"  /> 
		      </tr>
      	 </table>
  	 </odin:groupBox>

    <odin:groupBox title="未就业">
	    <table  id="wjy" style="display:none">
		<tr>
	     <odin:select  property="ajc093" label="未就业原因" codeType="AJC093"   />
	     <odin:select property="syflag" label="是否失业登记" codeType="SYFLAG"   />
		</tr>
		<tr>
			<odin:numberEdit property="aae044" label="失业登记时间" maxlength="8"/>
			<odin:select property="adc310" label="就业困难人员类别" codeType="ADC310"  />
			<odin:select property="aae100" label="就业困难人员认定情况" codeType="SYRDQK"    />
		</tr>
		<tr>
			
			<odin:numberEdit property="bc0933" label="失业认定时间" maxlength="8"/>
			<odin:select property="bae022" label="证件类型" codeType="BAE022"   />
			<odin:numberEdit property="acc06j" label="发证时间"/>
		</tr>
		</table>
	</odin:groupBox>
	<table>
	    <tr>  
	     <odin:select  property="ylcbqk" label="养老保险" codeType="YLCBQK"   /> 
	     <odin:select  property="ybcbqk" label="医疗保险" codeType="YBCBQK"    /> 
	      <odin:select  property="shcbqk" label="失业保险" codeType="SHCBQK"   /> 
		</tr>
		<tr>  
	     
		 <odin:select  property="gscbqk" label="工伤保险" codeType="GSCBQK"  />
		 <odin:select  property="sycbqk" label="生育保险" codeType="SYCBQK"   />
		 <odin:select  property="wcbyy" label="未参保原因" codeType="WCBYY"  /> 	
		</tr>
		<tr>  
	     
	     <odin:textEdit property="aae013" label="备注" size="70" colspan="4"/>
	     <TD><odin:button text="保存"  handler="save"/></TD><TD><odin:button text="取消"  handler="cancel"/></TD>
		</tr>
		<tr>   
	     <odin:textEdit property="dcdj" label="" size="100" colspan="6" readonly="true"/>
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
					getBassicMess(aac002,getMessSucc,null);
					
				}
			)
</script>
</odin:base>
</body>
</html>

