<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<title>补缴医保缴费年限申请</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="verteransApply.js"></script>
<script type="text/javascript" src="getOrgStub.js"></script>
<script type="text/javascript" src="getInsurStub.js"></script>
<script type="text/javascript" src="calculateStub.js"></script>
<script type="text/javascript" src="getAae200AndAae030Stub.js"></script>
<script type="text/javascript" src="getCollectMonthsStub.js"></script>
<script type="text/javascript" src="getAab454Stub.js"></script>
<script type="text/javascript" src="getPaymentageLimitStub.js"></script>
<script type="text/javascript" src="checkContinueStub.js"></script>
<script type="text/javascript" src="getEab014Stub.js"></script>
</head>
<body>
<odin:base>
<odin:form   action="/com/insigma/siis/local/module/fundcollection/veteransApply/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="计算(<U>C</U>)" handler="compute" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<tags:SysParam/>
<table width="100%" >     
<tr>
	<td>
		<odin:groupBox title="人员参保信息"> 
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			   		<odin:select property="aaz001" editor="false" width="220" label="单位名称" required="true" invalidText="单位名称不能为空"   onchange="getSelect()"/>
			   		<odin:select property="aaa121" label="业务类型" data="['A20135','退役军人退休补缴年限申请']"  value="A20135" readonly="true" required="true"></odin:select>
			   		<odin:numberEdit property="eac003_s"  validator="validator" required="true" invalidText="补缴月数不能为空" label="补缴月数" />
			   		<td width="150"></td>
			   		<td width="150"></td>
			   		<odin:hidden property="aac006"/>
			   		<odin:hidden property="aac004"/>
			   		<odin:hidden property="aae140"/>
			   		<odin:hidden property="aac003" />
			   </tr>
			   <tr>
			   <odin:dateEdit property="fykssj" label="服役开始时间" format="Ym"></odin:dateEdit>
			   <odin:dateEdit property="fyjssj" label="服役结束时间" format="Ym" onchange="jsmonth()"></odin:dateEdit>
			   <odin:numberEdit property="month" label="服役月数" required="true" onchange="monthOnchange()"/>
			   </tr>
			   <tr>
			   <odin:dateEdit property="azkssj" label="安置开始时间" format="Ym"></odin:dateEdit>
			   <odin:dateEdit property="azjssj" label="安置结束时间" format="Ym" onchange="jsst()"></odin:dateEdit>
			   <odin:numberEdit property="azmonth" label="安置月数" />
			   </tr>
			   <tr>
			   		<odin:numberEdit property="eac003" disabled="true"  label="缴费月数" />
			   		<odin:numberEdit property="aae200" disabled="true"  label="视同缴费月数" />
			   		<odin:textEdit property="aae005" label="联系电话"></odin:textEdit>
			   </tr>
			   <tr>
			   		<odin:numberEdit property="tydjys" disabled="true"  label="断缴月数" />
			   		<odin:numberEdit property="tybjys" disabled="true"  label="可补缴月数" />
			   		<odin:numberEdit property="tystnx" disabled="true"  label="折算视同年限" />
			   </tr>
			   <tr>
			   		
			   		<odin:select property="aab033" editor="false" data="['2','税务征收'],['3','经办机构自收']"  onchange="setAab033" label="征收方式" required="true" invalidText="征收方式不能为空" />
			   		<odin:select property="eaa035" codeType="EAA035" value="2" label="缴费方式" readonly="true" required="true" invalidText="缴费方式不能为空"/>
			   		<odin:select property="eaz133" codeType="EAZ133"  label="汇总结算方式"  required="true" invalidText="汇总结算方式不能为空"/>
			   </tr>
		  </table>
		  <odin:hidden property="aac001" />
		  <odin:hidden property="aaz157" /> <!-- 人员保险明细ID -->
		  <odin:hidden property="aaz159" />
		  <odin:hidden property="ezd001" />
		  <odin:hidden property="aaa115" value="81"/>
		</odin:groupBox>                   		
	</td>	
</tr>
</table>
<div id="div_grid2"></div>
<odin:groupBoxNew  property="hidd" contentEl="div_grid2">
	<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
	<odin:editgrid property="grid1" title="" width="795" height="180" applyTo="div_grid2">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aaz157" />
			<odin:gridDataCol name="aaz159" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aab033" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="eaa048" />
			<odin:gridDataCol name="eac003" />
			<odin:gridDataCol name="eaz036" />
			<odin:gridDataCol name="eaz037" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="委托关系ID" width="20" dataIndex="aaz157" hidden="true"/>
			<odin:gridColumn header="参保关系ID" width="20" dataIndex="aaz159" hidden="true"/>
			<odin:gridColumn header="姓名" width="100" dataIndex="aac003" hidden="true"/>
			<odin:gridColumn header="险种" width="100" dataIndex="aae140" editor="select" edited="false"/>
			<odin:gridColumn header="特殊标志" width="60" dataIndex="ezd001" editor="select" edited="false"/>
			<odin:gridColumn header="征收方式" width="120" dataIndex="aab033" editor="select" codeType="AAB033" edited="false" />
			<odin:gridColumn header="缴费基数" width="70" dataIndex="aic020" editor="text" edited="true" />
			<odin:gridColumn header="划账基数" width="70" dataIndex="eaa048"  hidden="true" editor="text" edited="true" />
			<odin:gridColumn header="补缴月数" width="40" dataIndex="eac003" editor="text" edited="true"/>
			<odin:gridColumn header="起始年月" width="100" dataIndex="eaz036" editor="text" edited="true" hidden="true"/>
			<odin:gridColumn header="结束年月" width="100" dataIndex="eaz037" editor="text" edited="true" hidden="true" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
	</odin:editgrid>
</odin:groupBoxNew>
</odin:form>
<div id="div_grid1"></div>           
<odin:editgrid property="grid2" width="795" height="240" applyTo="div_grid1">
		<odin:gridJsonDataModel>
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aic020" />
			<odin:gridDataCol name="aic020_s" />
			<odin:gridDataCol name="eaa048" />
			<odin:gridDataCol name="eac003" />
			<odin:gridDataCol name="eaz036" />
			<odin:gridDataCol name="eaz037" />
			<odin:gridDataCol name="aae022" />
			<odin:gridDataCol name="aae023" />
			<odin:gridDataCol name="aae020" />
			<odin:gridDataCol name="aae021" />
			<odin:gridDataCol name="aae024" />
			<odin:gridDataCol name="aae025" />
			<odin:gridDataCol name="aae026" />
			<odin:gridDataCol name="aae027" />
			<odin:gridDataCol name="aae028" />
			<odin:gridDataCol name="aae029" />
			<odin:gridDataCol name="ezd001" />
			<odin:gridDataCol name="aae058_s"  />
			<odin:gridDataCol name="aae058" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn header="险种" width="40" dataIndex="aae140" editor="select" />
			<odin:gridColumn header="特殊标志" width="40" dataIndex="ezd001" editor="select" />
			<odin:gridColumn header="缴费基数" width="40" dataIndex="aic020" />
			<odin:gridColumn header="缴费月基数" width="40" dataIndex="aic020_s" />
			<odin:gridColumn header="划账基数" width="40" hidden="true" dataIndex="eaa048" />
			<odin:gridColumn header="补缴月数" width="30" dataIndex="eac003" />
			<odin:gridColumn header="起始年月" width="40" dataIndex="eaz036" hidden="true"/>
			<odin:gridColumn header="结束年月" width="40" dataIndex="eaz037" hidden="true" />
			<odin:gridColumn header="单位应缴" width="60" dataIndex="aae020" />
			<odin:gridColumn header="单位划账" width="60" hidden="true" dataIndex="aae021" />
			<odin:gridColumn header="个人应缴" width="60" dataIndex="aae022" />
			<odin:gridColumn header="个人划账" width="60" hidden="true"  dataIndex="aae023" />
			<odin:gridColumn header="财政应缴" width="60" dataIndex="aae024" hidden="true"/>
			<odin:gridColumn header="财政划账" width="60" dataIndex="aae025" hidden="true" />
			<odin:gridColumn header="个人账户应缴统筹金额"  width="60" dataIndex="aae026" hidden="true"/>
			<odin:gridColumn header="个人账户应缴筹划账金额"  width="60" dataIndex="aae027"hidden="true" />
			<odin:gridColumn header="其他来源二应缴金额" width="60"  dataIndex="aae028" hidden="true"/>
			<odin:gridColumn header="其他来源二应缴划账户金额" width="60"  dataIndex="aae029"hidden="true" />
			<odin:gridColumn header="个账总金额" hidden="true" width="60"  dataIndex="aae058_s"/>
			<odin:gridColumn header="缴费总金额" width="40" dataIndex="aae058" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>
	</odin:editgrid>		
<script>
		Ext.onReady(function(){		
		
			var aac001='<%=request.getParameter("aac001")%>';
	    	if(aac001!="null"&&aac001!=""){
				odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    	}	

			//document.all.aae003.value = SysParam.opym;
			odin.ext.getCmp('hidd').hide();
			odin.setSelectValue('aaa121','A20135');
			odin.ext.getCmp('eac003_s').disable();
			
		});
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

