<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>生育待遇核定</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="checkOneYearStub.js"></script>
<script type="text/javascript" src="maternityBenefitConfirm.js"></script>
<script type="text/javascript" src="checkAreadyConfirmStub.js"></script>
<script type="text/javascript" src="checkContinuousCollectStub.js"></script>
<script type="text/javascript" src="checkJoinInsuranceStub.js"></script>
<script type="text/javascript" src="get12AveragePayStub.js"></script>
<script type="text/javascript" src="calcMaternityBenefitStub.js"></script>
<script type="text/javascript" src="querySpouseinfoStub.js"></script>
<script type="text/javascript" src="retrieveOweStub.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="selectBenefitStub.js"></script>
<script type="text/javascript" src="loadMaternityBenefitFlagStub.js"></script>
<script type="text/javascript" src="getMedicineByIdStub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>
<script type="text/javascript" src="query0Stub.js"></script>
<script type="text/javascript" src="checkaaz001Stub.js"></script>
<script>
	  <odin:gridJsonDataModel id="aaz231" root="data" totalProperty="totalCount">				  
		  <odin:gridDataCol name="aka020"/>
		  <odin:gridDataCol name="ake002"/>
		  <odin:gridDataCol name="aka021"/>
		  <odin:gridDataCol name="aka074"/>
		  <odin:gridDataCol name="aka052"/>
		  <odin:gridDataCol name="aka068"/>	
		  <odin:gridDataCol name="ake003"/>
		  <odin:gridDataCol name="aka063"/>		
		  <odin:gridDataCol name="aka065"/>	 
		  <odin:gridDataCol name="aka070"/>	 
	      <odin:gridDataCol name="ake001"/>	 
		  <odin:gridDataCol name="aaz231" isLast="true"/>
	  </odin:gridJsonDataModel>
	  <odin:dataStore name="myDataStore" url="/com/insigma/siis/local/module/injurymgmt/medfeereimburse/SearchMedicineAction.do?method=searchMedicine" >
	  </odin:dataStore>
	  <odin:template name="medicineSearchCandidateTpl">
		'<tpl for="."><div class="search-item" style="width=500px">',
		'<p><span class="listname">{ake002}</span>,<span class="listsex">{aka070}</span>',
		'<span class="lista">{ake003}</span>,<span class="listb">{aka065}</span></p>',
		'</div></tpl>'
	  </odin:template> 
			  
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
	
	function checkbox3(){
	var select3=document.getElementById("select3").value;
	if(select3=="1"){
	document.getElementById("div_3").style.display="";
			document.all.jeflag.value="1";
	}else{
		document.getElementById("div_3").style.display="none";
			document.all.jeflag.value="0";
	}
		
	} 
</script>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true" fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true" fn="calBenefit"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected ="doSelect"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="计算(<U>C</U>)"  handler="calBenefit" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>	
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/maternitymgmt/benefitconfirm/SaveAction.do?method=save" method="post">
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->

<!--<odin:hidden property="aab001"/> 单位编码 
<odin:hidden property="aab004"/> 单位名称 
--><odin:hidden property="rowId" /><!-- 行号 -->
<odin:hidden property="akc021" />
<odin:hidden property="eae020" /><!--医保小险种类型-->
<odin:hidden property="aac001"/>
<odin:hidden property="aaz002"/>
<odin:hidden property="aac004"/>
<odin:groupBox title="生育待遇核定信息">
	<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
	 	<tr>
    		 <tags:BasicCorpInfoSimple selectSuccess="doChange4"/> 
			 <odin:select property="aab019" codeType="aab019" label="单位类型" readonly="true"></odin:select>
  		</tr>
	  	<tr>
	     	<odin:select property="amc026" label="生育津贴类别" codeType = "amc026" required="true" onchange="amc026Change"/> 
	     	<odin:select property="amc024" label="生育医疗类别" codeType = "amc024" required="true" onchange="amc024Change"></odin:select>
	     	<odin:select property="aaz313" label="单位预算性质" codeType = "tcq001" ></odin:select>
	     	                 
         	
	  	</tr>  
	  	<tr>
	  	<odin:dateEdit property="amc020" label="生育发生日期" required="true" onchange="checkConCollect(this)" />
	  		<odin:textEdit property="amc028" label="胎儿数"  value="1" required="true" onchange="amc028Change()"/> 	   	 
	     	<odin:select property="amc030" codeType="amc030" label="符合计生政策" required="true" onchange="amc024Change" value="1"></odin:select>
	     	
	     	
	     			    
	   	</tr>
	   	<tr>
	   	<odin:textEdit property="amc021" label="准生证号"/> 
	   		<odin:textEdit property="emc002" label="准生证核发部门"  />	
	     	<odin:dateEdit property="emc003" label="发证日期" onchange="emc003Change(this)" /> 
	   	 	
         					     
	   	</tr>
	   	<tr> 
	   	<odin:textEdit property="amc022" label="出生证号" /> 
	   		<odin:numberEdit property="emc001" label="月平均工资" onchange="emc001Change()"  required="true" />
	   		<odin:textIconEdit property="eac079" label="配偶社保编号" onchange="eac079Change()" iconClick="openEmpInfoCommonQuery"/> 
	     					     
	   	</tr>
	   	<tr>
	   	
	   	<odin:textEdit property="eac082" label="配偶姓名"  required="false"/> 
	   		<odin:select property="eac080" label="配偶证件类型" codeType="AAA029" />
	   		<odin:textEdit property="eac081" label="配偶证件号码" />  
	   	
	     	
		</tr>	
		<tr>
			<odin:select property="amc031" codeType="AMC031" label="是否为二胎及以上" required="true"></odin:select>
 	       <odin:select property="aae044"  required="true" hideTrigger="true" colspan="4"  minChars="2"  
 	       url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" 
 	       displayField="value" editor="true" tpl="odin.showValueAndFilterCodeFtl"  onchange="getInfo1" size="70" label="医疗机构"    />
 	       <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
 	       <odin:hidden property="akb020" />
 		</tr>
		<tr>
		<odin:select property="amc027" label="晚育标志" required="true" codeType="amc027"/>
			<odin:textEdit property="aae013" label="备注" colspan="6" width="420" />
		</tr>	
		
	</table>
	
</odin:groupBox>
		<odin:groupBox title="是否已享受医疗待遇">
			<odin:select required="true" property="select3" data="['0', '否'],['1', '是']" value="0" onchange="checkbox3()"></odin:select>
			<div id="div_3" style="display: none"><odin:textEdit
				property="ekb020" label="金额"></odin:textEdit> <odin:hidden
				property="jeflag" /></div>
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

<odin:groupBox title="支付信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label = "支付方式" codeType="aae145" required ="true"  onchange="aae145Change"/>
		   						<td>
		   							<odin:button handler="getBankAccount" text="获取绑定账号"></odin:button>
		   						</td><td></td>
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
		   						<odin:textEdit property="aae136" label="证件号码" />
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行" codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010" label="银行帐号" onchange="aae010Change()" />
		   						<td></td><td></td>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="ddd" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   					<tr>
		   						<odin:textEdit property="eaz049" label="开户银行" onchange="aae010Change()" />
		   						<odin:textEdit property="aae009" label="开户名" onchange="aae010Change()" />
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   		</tr>
		   		
		   	</table>
		</odin:groupBox>
                 				
<table width="100%">
	<tr>
		<td width="100%" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
		<td align="left" valign="top">
			<div id="grid2"></div>
		</td>
	</tr>
	<tr>
		<odin:numberEdit property="eac046" label="待遇总额"  readonly="true"/>
	</tr>
	<!--<tr>
		<td width="100%" valign="top">
			<div id="grid3"></div>
		</td>
	</tr>
--></table>

<odin:editgrid property="benefitList" applyTo="grid2" beforeedit="doChange" afteredit="doChange1" title="待遇信息" width="381" height="130" autoFill="false" >
<odin:gridDataModel>
  	<odin:gridDataCol name="aaa036" />
  	<odin:gridDataCol name="aaa036Name" />   
  	<odin:gridDataCol name="benefit" type="float"/>
  	<odin:gridDataCol name="benefit2" type="float" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  	<odin:gridColumn  id="ye3s1" header="待遇项目编码"  width ="110" dataIndex="aaa036" />
  	<odin:gridColumn  header="待遇项目名称"  width ="150"  dataIndex="aaa036Name" />
  	<odin:gridColumn  header="待遇金额"  width ="110"  dataIndex="benefit"  editor="text" edited="true"/>
  	<odin:gridColumn  header="最大医疗报销金额"  width ="110"  dataIndex="benefit2" hidden="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>	
</odin:editgrid>

<odin:gridSelectColJs name="amc029" codeType="AMC029"></odin:gridSelectColJs>

<odin:editgrid property="benefitList1" applyTo="grid1" title="计划生育手术费标准" width="392" height="130" autoFill="false" >
<odin:gridDataModel>
  	<odin:gridDataCol name="amc029" />   
  	<odin:gridDataCol name="beneft" type="float" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
	<odin:gridColumn  header="selectall" gridName="benefitList1" dataIndex="check" editor="checkbox" edited="true" width="50"/>
  	<odin:gridColumn  header="手术名称"  width ="160"  dataIndex="amc029" editor="select" codeType="amc029"/>
  	<odin:gridColumn  header="手术费用"  width ="150" dataIndex="benefit" isLast="true" editor="number" edited="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>	
</odin:editgrid>

		<odin:gridSelectColJs name="aka020"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aka063" codeType="aka063"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eke010" codeType="EKE010"></odin:gridSelectColJs>
		<odin:toolBar property="myToolBar">
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加(<U>N</U>)" handler="click" iconCls="iconToolBarBtnAdd" />
			<odin:separator />
			<odin:buttonForToolBar text="删除(<U>D</U>)" handler="click1" iconCls="iconToolBarBtnRemove" isLast="true" />
		</odin:toolBar>
		<odin:editgrid property="benefitList2"  autoFill="false" topBarId="myToolBar" counting="true" grouping="true" groupCol="费用分组" width="784" height="250" title="费用明细信息" beforeedit="getRow" afteredit="queryExpItem1">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="aka020" />
				<odin:gridDataCol name="ake001" />
				<odin:gridDataCol name="aka063" />
				<odin:gridDataCol name="aka074" />
				<odin:gridDataCol name="aka070" />
				<odin:gridDataCol name="aka052" />
				<odin:gridDataCol name="aka068" type="float" />
				<odin:gridDataCol name="akc226" type="float" />
				<odin:gridDataCol name="aae019" type="float" />
				<odin:gridDataCol name="aka069" type="float" />
				<odin:gridDataCol name="akc228" type="float" />
				<odin:gridDataCol name="aae013" />
				<odin:gridDataCol name="eke023" />
				<odin:gridDataCol name="eke024" />
				<odin:gridDataCol name="aaz231" />
				<odin:gridDataCol name="aka063" />
				<odin:gridDataCol name="aka065" />
				<odin:gridDataCol name="ake003" />
				<odin:gridDataCol name="eke010" />
				<odin:gridDataCol name="djxe" />
				<odin:gridDataCol name="ake007" />
				<odin:gridDataCol name="akc228" />
				<odin:gridDataCol name="akc268" />
				<odin:gridDataCol name="eke022" />
				<odin:gridDataCol name="费用分组" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="选择" width="40" dataIndex="check" editor="checkbox" edited="true"/>  
		  	<odin:gridColumn header="目录名称" minChars="2" dataIndex="aka020" hideTrigger="true" onSelect="getMedicineById1" tpl="medicineSearchCandidateTpl" pageSize="5" store="myDataStore" displayField="ake002" editor="select" edited="true" upperOrLower="1" width="140"/>
		  	<odin:gridColumn  header="目录编码"  dataIndex="ake001"  width="60"/>
		  	<odin:gridColumn  header="收费类别"  dataIndex="aka063"  editor="select"  edited="false" codeType="aka063"  width="60"/> 
		 	<odin:gridColumn hidden="true" header="规格"  dataIndex="aka074" width="60"/>
			<odin:gridColumn  hidden="true" header="剂型"  dataIndex="aka070" width="60"/>
			<odin:gridColumn hidden="true" header="单位" dataIndex="aka052" width="60"/>
			<odin:gridEditColumn  header="单价" selectOnFocus="true" dataIndex="aka068" editor="number" width="60"/>
			<odin:gridEditColumn header="数量" selectOnFocus="true" dataIndex="akc226" editor="number" width="60"/>
			<odin:gridColumn header="金额"  countType="sum" editor="number" edited="false" dataIndex="aae019" width="60"/>
			<odin:gridColumn header="自负比例" dataIndex="aka069" width="60"/>
			<odin:gridColumn header="自负金额" dataIndex="akc228" editor="number" edited="false" countType="sum" width="60"/> 
			<odin:gridEditColumn header="备注" dataIndex="aae013" edited="true" editor="text" width="80"/>
	
		  <odin:gridColumn hidden="true" dataIndex="eke023"/>
		  <odin:gridColumn hidden="true" dataIndex="eke024"/>
		  <odin:gridColumn hidden="true" header="目录ID" dataIndex="aaz231"/>
		  <odin:gridColumn hidden="true" header="发票" dataIndex="aka063"/>
		  <odin:gridColumn hidden="true" header="收费等级" dataIndex="aka065"/>
		  <odin:gridColumn hidden="true" header="目录类别" dataIndex="ake003"/>
		  <odin:gridColumn hidden="true" header="限制标志" dataIndex="eke010" editor="select" codeType="EKE010" width="80"/>
		  <odin:gridColumn hidden="true" header="单价限额" dataIndex="djxe" width="80"/>
		  <odin:gridColumn hidden="true" header="费用发生日期" dataIndex="ake007" edited="true" editor="number" width="100"/>
		  <odin:gridColumn hidden="true" header="自付金额" dataIndex="akc228"/>
		  <odin:gridColumn hidden="true" header="超限价自付金额" dataIndex="akc268"/>
		  <odin:gridColumn hidden="true" header="合计自负费用" dataIndex="eke022"/>
		  <odin:gridColumn hidden="true" dataIndex="费用分组" isLast="true"/>
		</odin:gridColumnModel>
	<odin:gridJsonData>
 		{
        	data:[]
    	}				
	</odin:gridJsonData>
		</odin:editgrid>
</odin:form>     	   	
</odin:base>
</body>
</html>


