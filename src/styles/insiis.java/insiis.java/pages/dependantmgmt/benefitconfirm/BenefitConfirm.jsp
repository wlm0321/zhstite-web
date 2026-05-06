<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<script type="text/javascript" src="BenefitConfirm.js"></script>
<script type="text/javascript" src="checkDeathStub.js"></script>
<script type="text/javascript" src="checkStatusStub.js"></script>
<script type="text/javascript" src="checkInsuranceStub.js"></script>
<script type="text/javascript" src="aac001_findStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<script type="text/javascript" src="findAddressStub.js"></script>
<script type="text/javascript" src="calculateInjuryBenefitStub.js"></script>
<script type="text/javascript" src="basicVerifyStub.js"></script>
<script type="text/javascript" src="searchaae010Stub.js"></script>
<script type="text/javascript" src="getReciAccStub.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>供属待遇核定</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo  onPersonSelected="eac001Change"/>
<odin:form action="/com/insigma/siis/local/module/dependantmgmt/benefitconfirm/SaveAction.do?method=save" method="post">

<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar    text="计算(<U>C</U>)" handler="searchValue" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar  isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>	
<tags:SysParam/>
			   
		<odin:groupBox title="业务信息">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut/>	   			   
			   <tr>
			   	<tags:BasicCorpInfoSimple  dispWidth="246"  label="单位查询"  required="true"/>
			   	<odin:select property="aac009"  codeType="aac009" label="户口性质" />
			   </tr>
			   <tr>
			   	 <odin:select property="eac049"  codeType="eac049" label="供养类型"  required="true" onchange="searchValue"/>
			     <odin:select property="aae144"  codeType="aae144" label="供养关系"  required="true" onchange="searchValue"/>   
			     <odin:select property="aic333"  codeType="aic333" label="孤寡标志" required="true"  onchange="searchValue"/>	
			   	 
			   </tr>
			   <tr>			   	 
			   	 <odin:textEdit property="eac050" label="供养费" required="true"/>
			   	 <odin:dateEdit property="eae007" label="享受开始年月" format="Ym" required="true" onchange="searchValue()"/>
			   	 <odin:dateEdit property="eae008" label="享受结束年月" format="Ym"/>			   	 		   	 		
			   </tr>
			   <tr>
				 <odin:select property="aab301" label="所属行政区代码" codeType="AAB301" readonly="true" />
				 <odin:select property="eab009" label="所属镇/街道" codeType="EAB009" readonly="true"/>
				 <odin:select property="eab030" label="所属社区/村" codeType="EAB030" readonly="true"/>
				</tr>
			    <tr>			   	 
			   	 <odin:textEdit property="aae006" label="地址(收件人)" />
			   	 <odin:textEdit property="aae007" label="邮编(收件人)" />
			   	 <odin:textEdit property="aae005" label="联系电话(收件人)" />			   	 		   	 		
			   </tr>
			   
			   
			   
			   <tr style="none">      
			      
				   	<odin:hidden property="eac101" /> 		       	
			   </tr>
			 			   			   
			   <tr>
		   			<odin:textEdit property="aae013" label="备注" colspan="5" size="79"/>
		   			<td id="hide" style="display: none;"><odin:checkbox property="flag" label="是否一次性支付" onclick="searchValue1()" /></td>		
		   		</tr>
		   	  <tr>
		   	  	 <odin:textEdit property="eje003" label="精简前工作" />
 				 <odin:textEdit property="eje009" label="精简工作年限" />	  
			   	 <odin:textEdit property="eje005" label="精简退职时间" />		   	  		   	  
			  </tr>
			  <tr>
			   	 <odin:textEdit property="eje007" label="已享受种类" />
			   	 <odin:textEdit property="eje008" label="已享受金额" />		   	  		   	  
			  </tr>
			   <tr>
		   	  	 	  		   	  
			  </tr>
			</table>
		</odin:groupBox> 
		
		<odin:groupBox title="通知信息"> 
	   		<label><input type="checkbox" id="check1"  value="true" onclick="checkbox1()" />短信送达</label>
			<label><input type="checkbox" id="check2" value="true" onclick="checkbox2()"/>邮寄送达</label>
	        <odin:hidden property="sendflag"/>
	   		<div id="div_2" style="display:none">
		        <odin:textEdit property="aae007s"  label="邮政编码"></odin:textEdit>
		        <odin:textEdit property="addressee" label="收件人"></odin:textEdit>
			    <odin:textEdit property="aae006s"  label="地址" width="700"></odin:textEdit>
	   		</div>
	   		<div id="div_1" style="display:none">
		        <odin:textEdit property="eac101s" label="手机"></odin:textEdit>
			    <odin:textEdit property="messagecontents" label="短信内容" width="700" ></odin:textEdit>
	   		</div>
			<div higth="15px"/> 
		</odin:groupBox>
		
		<odin:groupBox title="死亡人员信息">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut/>
			   <tr>
			     <odin:textIconEdit property="eac001" label="社保编码" onchange="aac001finds()" iconClick="openEmpInfoCommonQuery" />
			     <odin:select property="aaa029" label="证件类型" codeType="aaa029" readonly="true"/>			     
				 <odin:textEdit property="aae135" label="证件号码"readonly="true"/>			     
			   </tr>
			   <tr>
			     <odin:textEdit property="aac003" label="姓名" readonly="true"/>
			     <odin:select property="aac004"  codeType="aac004" label="性别" readonly="true"/>
				 <odin:dateEdit property="aac006" label="出生日期"  readonly="true"/>			     			     
			   </tr>
			   <tr>
				 <odin:dateEdit property="alc040" label="死亡日期" onchange="doChangeDate(this)" />
				 <odin:numberEdit property="elc001" label="缴费基数" decimalPrecision="2" />	
				 <td id="hide1" style="display: none;" width="80" colspan="2" rowspan="2">
		   				<table>
		   					<tr>
		   						<td>
		   							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		   						</td>
		   						<td align="center" >
		   							<odin:button text="计算" handler="doCount"/>
		   						</td>
		   					</tr>
		   				</table>
		   			</td>	     			     
			   </tr>
			   
			   
			</table>
		</odin:groupBox>  	   
			   
		
	
		
		
		 
  <tr>
	<td>		   
		<odin:groupBox title="支付信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label="支付方式"  filter=" aaa102 in ('11')" value="11" codeType="aae145" required="true" onchange="aae145Change"/>
		   						<td></td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   	 	<tr>
		   			<td>
		   		 		<table id="bbb" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   						<odin:textEdit property="eac014"label="收款人姓名"></odin:textEdit>
		   						<odin:textEdit property="eac015" label="收款人地址" />
		   						<odin:numberEdit property="eac016" label="收款人邮编" maxlength="6"></odin:numberEdit>
		   					</tr>
		   				</table>
		   			</td>	
		   		</tr>
		   	
		   		<tr>
		   			<td>
		   		 		<table id="ccc" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021" size="23" onchange="eae021Change"/>
		   						<odin:textEdit property="aae133" label="领取人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" onchange="aae136change()"/>
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行" codeType="aae008" size="24"/>
		   						<odin:textEdit property="aae010" label="银行帐号"  />
		   					    <odin:textEdit property="eaz049" label="异地开户银行" />
		   					</tr>
		   					 <tr>			   	 
			   	                   <odin:textEdit property="eac014" label="姓名(收件人)" />
			   	                   <odin:textEdit property="eac015" label="地址(收件人)" />
			   	                   <odin:textEdit property="eac016" label="邮编(收件人)" />			   	 		   	 		
			                 </tr>
		   				</table>
		   			</td>
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="ddd" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   					<tr>
		   						<odin:textEdit property="eaz049_" label="开户银行"  />
		   						<odin:textEdit property="aae009" label="开户名" />
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   		</tr>
		   	</table>
		</odin:groupBox>
	</td>
</tr>

	

<odin:editgrid property="list"   title="待遇发放项目" height="200" width="774" sm="row"  groupCol="hz"  counting="true" grouping="true" >
	<odin:gridDataModel>
			<odin:gridDataCol name="hz" /> 
 			<odin:gridDataCol name="aaa036" />
 			<odin:gridDataCol name="aaa037" />
 			<odin:gridDataCol name="eac062" /> 
 			<odin:gridDataCol name="eac063" />
 			<odin:gridDataCol name="aae041" /> 
 			<odin:gridDataCol name="aae019" isLast="true"/>
 			

	</odin:gridDataModel>
	<odin:gridColumnModel>
		   <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
 			<odin:gridColumn id="yes" header="待遇项目代码" width="60" dataIndex="aaa036" />			
 			<odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" width="200" /> 	
 			<odin:gridColumn  header="待遇开始时间" dataIndex="aae041" width="60" /> 	
 			<odin:gridColumn  header="待遇金额" dataIndex="aae019" editor="number" countType="sum" decimalPrecision="2" edited="false" width="60" renderer="defaultSumRender" />
			<odin:gridColumn  header="补发月数" dataIndex="eac062" width="60"/>
 		    <odin:gridColumn  header="补发金额" dataIndex="eac063" width="60"  editor="number" countType="sum" decimalPrecision="2"  edited="false" isLast="true" renderer="defaultSumRender" />
 			
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
       		data:[]
   		}
	</odin:gridJsonData>		
</odin:editgrid>	

<odin:hidden property="eab001"/><!-- 单位编码 -->
<odin:hidden property="aae044"/><!-- 单位名称 -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="eae003"/>
<odin:hidden property="aaa036"/>
<odin:hidden property="eie001"/>
<odin:hidden property="aae159"/><!-- 人员参保关系ID-->
<odin:hidden property="aaz253"/><!-- 死亡人员ID -->
<odin:hidden property="aac004"/><!-- 性别 -->
<odin:hidden property="aac006_find"/><!-- 救助人员出生年月 -->
<odin:hidden property="eje006"/>

<script>
	Ext.onReady(function(){
		if(MDParam.param1 == "RTTRMT_CALC_INJURY"){
			document.getElementById("hide").style.display="";
			document.getElementById("hide1").style.display="";
			odin.loadDataForSelectStore('eac049','EAC049',null,"aaa105='93'");
			odin.setSelectValue("eac049","17");
			
		}
		if(MDParam.param1 == "RTTRMT_CALC_SHJZ"){
			document.getElementById("hide").style.display="none";
			document.getElementById("hide1").style.display="none";
			odin.loadDataForSelectStore('eac049','EAC049',null,"aaa105 in ('90','91','92')");
		}
	});	
	
	function checkbox1(){
		var check1=document.getElementById("check1");
		var check2=document.getElementById("check2");
		if(check1.checked){
			//document.getElementById("check2").checked=false;
			document.getElementById("div_1").style.display="";
			//document.getElementById("div_2").style.display="none";
			if(check2.checked){
				document.all.sendflag.value="3";	
			}else{
				document.all.sendflag.value="2";
			}		
		}else{
			document.getElementById("div_1").style.display="none";
			if(check2.checked){
				document.all.sendflag.value="1";	
			}else{
				document.all.sendflag.value="0";
			}
		}
	}
	
	function checkbox2(){
		var check1=document.getElementById("check1");
		var check2=document.getElementById("check2");
		if(check2.checked){
			//document.getElementById("check1").checked=false;
			document.getElementById("div_2").style.display="";
			//document.getElementById("div_1").style.display="none";
			if(check1.checked){
				document.all.sendflag.value="3";	
			}else{
				document.all.sendflag.value="1";
			}			
		}else{			
			document.getElementById("div_2").style.display="none";
			if(check1.checked){
				document.all.sendflag.value="2";	
			}else{
				document.all.sendflag.value="0";
			}
		}	
	}
</script>

</odin:form>	 
</odin:base>
</body>
</html>
<tags:SysCalControl/>

