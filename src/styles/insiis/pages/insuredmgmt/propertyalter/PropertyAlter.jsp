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
<body >
<odin:base>
<script type="text/javascript" src="getPersonnelPropertyStub.js"></script>
<script type="text/javascript" src="PropertyAlter.js"></script>
<tags:ShortcutKey/>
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
<tags:BasicEmpInfo onPersonSelected="getPersonInfo" onPersonCleared=""/>

<odin:form action="/com/insigma/siis/local/module/insuredmgmt/propertyalter/SaveAction.do?method=save" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="人员特殊属性信息">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>  
			     <odin:textEdit  property="aae135" label="证件号码" maxlength="18" required="true" onchange="CheckIdCard()"/> 
				 <odin:textEdit property="aac003" label="姓名" maxlength="50" required="true"/>
			     <odin:select property="aaa029" label="证件类型" required="true" value="1" codeType="AAA029" />
				</tr>
				<tr>  
			     <odin:select property="aac004" label="性别" required="true" codeType="AAC004" /> 
				 <odin:dateEdit property="aac006_str" label="出生日期" required="true" />
			     <odin:dateEdit property="aac007_str" label="参加工作日期" onchange="CheckAge(this)" required="true"/>
				</tr>

			   <tr>		     
				 <odin:select property="aac019"  label="特殊工种"  codeType="AAC019" required="true" value="0" />
				 <odin:select property="eac076" label="特殊人员类别"  codeType="EAC076" value="00" required="true"  />
				 <odin:textEdit property="eac065" label="特殊工种月数" maxlength="2" required="true" value="0"/>
			   </tr>
			   
			   	<tr>  
				 <odin:textEdit property="aac028" label="农民工标识"    required="true" />
				<!--   <odin:textEdit property="eac072" label="双缴双保标识"  value="0" codeType="EAC072"  required="true"/>   -->
				 <odin:textEdit property="eac125" label="农婚知青标识"  required="true" />
				</tr> 
				 
				<tr>  
				<!-- <odin:textEdit property="aac028" label="协议参保标识"    value="0" codeType="AAC028" required="true" />  -->
				<!-- <odin:textEdit property="eac072" label="双缴双保标识"  value="0" codeType="EAC072"  required="true"/>  -->
				 <odin:textEdit  property="eac143" label="老知青标识"   required="true" />
				</tr>  
				
			     <tr>  
			     <odin:textEdit  property="aae135" label="专业技术职务" maxlength="18" required="true" onchange="CheckIdCard()"/> 
				 <odin:textEdit property="aac003" label="国家职业资格等级" maxlength="50" required="true"/>
			     <odin:select property="aaa029" label="行政职务" required="true" value="1" codeType="AAA029" />
				</tr> 
			   <tr>
			     <odin:select property="aac013"  label="用工性质" codeType="AAC013" required="true" value="9"/>
				 <odin:select property="aaa152"  label="军转级别" codeType="AAA152" required="true" value="00"/>
				 <odin:textEdit property="aac022" label="军龄" value="0"/>
			   </tr>
			   <tr>
				 <odin:select property="aaa154"  label="荣誉级别" codeType="AAA154" required="true" value="000" onchange="fiterAaa054"/>
				 <odin:dateEdit property="aaa054"  label="荣誉年月" value="1900-01"  format="Y-m" disabled="true" onchange="changeAaa054(this)"/>
				 <odin:select property="eac075"  label="公务员标记" codeType="EAC075" value="0"  required="true" />
			   </tr>
			   <tr>
				 <odin:select property="eac077" label="二乙"  value="0" codeType="EAC077"  required="true"/>
				 <odin:select property="eac078" label="建国前老工人" codeType="EAC078"  value="0"  required="true" /> 
				 <odin:select property="aaa179" label="从业状态"  value="2" codeType="AAA179"  required="true"/>
			   </tr>
			   <tr>
			     <odin:select property="eac113" label="享受财政补贴标志"   codeType="EAC113" />
			     <odin:select property="eac115" label="享受遗嘱标志"   codeType="EAC115" value="0"/>
			   </tr>	   			   			   		   
			   <tr>
				 <odin:hidden property="aac001"/> 
				 <odin:hidden property="aac003"/>
				 <odin:hidden property="eac001" /> 			 
			   </tr>   		   
			</table>
		</odin:groupBox>	
     </td>
  </tr>
   <tr>
     <td>
		<odin:groupBox title="变动信息记录">
		  <table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
		    <odin:tabLayOut />
			    <tr>  
			     <odin:textEdit  property="aae160" label="变更原因" maxlength="18" required="true" /> 
				 <odin:textEdit property="aae035" label="变更时期" maxlength="50" required="true"/>
			     <odin:textEdit property="eae001" label="表名" />
				</tr>
				 <tr>  
			     <odin:textEdit  property="aae122" label="变更项目" maxlength="18" required="true" /> 
				 <odin:textEdit property="aae123" label="变更前信息" maxlength="50" required="true"/>
			     <odin:textEdit property="aae124" label="变更后信息" />
				</tr>
				 <tr>  
			     <odin:textEdit  property="aae121" label="变更项中文含义" maxlength="18" required="true" /> 
				</tr>
		  </table>
		</odin:groupBox>	
     </td>
  </tr>
</table>
</odin:form>
<script>
	Ext.onReady(function(){		

	});
</script>
</odin:base>
</body>
</html>

