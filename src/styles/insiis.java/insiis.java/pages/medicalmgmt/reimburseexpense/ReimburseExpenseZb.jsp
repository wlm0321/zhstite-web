<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>职工医保报销业务</title>
<style type="text/css">
	    .listname {
		font-family: "黑体", "宋体";
		font-size: 10px;
		font-weight: bold;
	}
	
.upper{
	text-transform: uppercase; 
}
.lower{
	text-transform:lowercase;
}
</style>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="doDiseaseStub.js"></script>
<script type="text/javascript" src="getAddressStub.js"></script>
<script type="text/javascript" src="getAka035KeyAndValueStub.js"></script>
<script type="text/javascript" src="checkMedReiReg1Stub.js"></script>
<script type="text/javascript" src="checkMedReiRegStub.js"></script>
<script type="text/javascript" src="findAcountInfoStub.js"></script>
<script type="text/javascript" src="saveMedExpInfStub.js"></script>
<script type="text/javascript" src="findPayListInfoStub.js"></script>
<script type="text/javascript" src="findRecListInfoStub.js"></script>
<script type="text/javascript" src="findRegInfoStub.js"></script>
<script type="text/javascript" src="checkPeopleStub.js"></script>
<script type="text/javascript" src="queryQualificationStub.js"></script>
<script type="text/javascript" src="getHospitalInfoByCodeStub.js"></script>
<script type="text/javascript" src="getMedicineByIdStub.js"></script>
<script type="text/javascript" src="ReimburseExpense.js"></script>
<script type="text/javascript" src="getKc20Stub.js"></script>
<script type="text/javascript" src="saveInfoStub.js"></script>
<script>
				
	function openDiseaseInfoCommonQuery(){
		if(unchange=='1')	{
			return;
		}
    var aac001=document.all.aac001.value;
    var aka130=document.all.aka130.value;
    var aae031=document.all.aae031.value;
	var rs=window.showModalDialog(contextPath+"/pages/common/openDiseaseInfoCommonQueryAction.do?a="+aac001+"&b="+aka130+"&d="+aae031+"",null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
	if(rs){
		if(rs.aaz107!=null&&rs.aaz107!=""){
			document.all.aae044.value=rs.aae044;   
	        document.all.aaz107.value=rs.aaz107;
	       	odin.setSelectValue("sakb020",rs.aae044);
		}
		odin.setSelectValue("saka120",rs.aka121);  //病种名称
		document.all.aka121.value=rs.aka121;
		document.all.jbbm.value=rs.aka120;
		}
	}	
	function qingKong(){
		odin.reset();
	}
	<odin:gridJsonDataModel id="aaz231" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aka020" />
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
	<odin:dataStore name="myDataStore" url="/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/SearchMedicineAction.do?method=searchMedicine" >
	</odin:dataStore>
	<odin:template name="medicineSearchCandidateTpl">
		'<tpl for="."><div class="search-item" style="width=500px">',
		'<p><span class="listname">{ake002}</span>,<span class="listsex">{aka070}</span>',
		'<span class="lista">,{aka065}</span>,<span class="listb">{ake003}</span></p>',
		'</div></tpl>'
	</odin:template> 
</script> 

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="调查(<U>S</U>)" handler="inquiry"/>
	<odin:separator />
	<odin:buttonForToolBar text="试算(<U>C</U>)" handler="save"/>
	<odin:separator />
	<odin:buttonForToolBar text="结算(<U>S</U>)" handler="update1"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="update1"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/Update2Action.do?method=update2" method="post">

<odin:groupBox title="就诊信息">
<table>
	<tr>
		<odin:select property="aka130" codeType="aka130" required="true" label="报销类型" required="true" size="15" onchange="filterAka078" />
		<odin:dateEdit property="aae030" label="开始时间" required="true" size="15" onkeydown="doTab1(this)" onchange="time(this)" /> 
		<odin:dateEdit property="aae031" label="结束时间" required="true" size="15" onkeydown="doTab(this)" onchange="queryQualification1(this)"   />
		<odin:select property="ake013" codeType="ake013" label="报销原因" required="true" size="15"/>
   </tr>
</table>
<table>
	<tr>
		<td>
		<table >
			<odin:select property="saka120" displayField="value" hideTrigger="true" minChars="2" onchange="getInfo" 
				url="/com/insigma/siis/local/module/common/search/SearchDiseaseAction.do?method=searchDisease" 
				editor="true" tpl="odin.showValueAndFilterCodeFtl" size="50" required="true" label="疾病名称" >
			</odin:select>
			<odin:textEdit property="gaoji" label="&nbsp;<a href=javascript:openDiseaseInfoCommonQuery();>高级</a>" width="0" />	  		   	  
                	
			<odin:select property="sakb020" displayField="value" hideTrigger="true" codeType="akb020" minChars="2" onchange="getInfo1" 
				url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" 
				editor="true" tpl="odin.showValueAndFilterCodeFtl" size="55" required="true" label="医院" filter="aaa102='33040032005'">		   
			</odin:select>
			<odin:textEdit property="gaoji1" label="&nbsp;<a href=javascript:openHospitalInfoCommonQuery();>高级</a>" width="0" />					     		     		       
		</table>
	</tr>
</table>
<table>
	<tr>
		<td colspan="2">
		<table id="div_table" style="display:block">
			<tr>
				<odin:select property="aae145" codeType="aae145" label="支付方式" required="true" size="15" filter=" aaa105='25' " onchange="cl" />
			</tr>
		</table> 
		</td> 
	    <odin:textEdit property="aae006" label="相关信息"  readonly="true"  colspan="6" size="90" />  
	    <odin:textEdit property="gww" label="<a href=javascript:openMailAddressAdmin();>高级</a>" width="-1" />     
	</tr>
	<tr style="display:none" >
		<td colspan="2">
			<table id="div_table1" style="display:block">
				<tr>
					<td width="4"></td>
					<odin:numberEdit property="ake008" label="发票张数" maxlength="4" size="16"/>
				</tr>
			</table>
		</td>
		<odin:textEdit property="eke009" label="发票号" colspan="2" size="50"/>
		<odin:select property="ekz013" codeType="ekz013" label="出院原因" size="12"/>
		<td>
			<table id="div_table" style="display:block">
				<tr>
					<td nowrap="nowrap" align="right"><odin:checkbox property="eke067" label="因公出差" /></td>
				</tr>
			</table>
		</td>
	</tr>
</table>
</odin:groupBox>
<table>
	<tr>
		<td>
			<table>	 
				<odin:numberEdit property="eke113" label="累计已付起付线" maxlength="16" size="16"/>
			</table>
		</td>
	</tr>
</table>

<odin:hidden property="ake020"/>
<odin:hidden property="akc190"/>
<odin:hidden property="ake023"/>
<odin:hidden property="akc021"/>
<odin:hidden property="eae020"/>
<odin:hidden property="aka1301"/>
<odin:hidden property="aac001"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae044"/> 
<odin:hidden property="rowId"/> 
<odin:hidden property="eke052"/>
<odin:hidden property="ake002"/>
<odin:hidden property="aaz231"/>
<odin:hidden property="aaz107"/>
<odin:hidden property="aaz267"/>
<odin:hidden property="prepayFlag"/>
<odin:hidden property="aaz217"/>
<odin:hidden property="aaz218"/>
<odin:hidden property="aka078"/>
<odin:hidden property="aaz216"/>
<odin:hidden property="jbbm"/>
<odin:hidden property="aka120"/>
<odin:hidden property="aka121"/>
<odin:hidden property="akb020"/>   
<odin:hidden property="baocun"/> 
<odin:hidden property="jisuan"/> 
<odin:hidden property="eke082"/>  
<odin:hidden property="daying"/>	
<odin:hidden property="flag"/>	
<odin:hidden property="aae140"/>
<odin:hidden property="ekc001"/>	
<odin:hidden property="tzflag"/>
<odin:hidden property="eke100"/>
<odin:hidden property="aaz308_7200"/>

<odin:gridSelectColJs name="aka020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka063" codeType="aka063"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke010" codeType="EKE010"></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="click" tooltip="增加行数据"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar text="删除" isLast="true" handler="click1" tooltip="删除行数据"></odin:buttonForToolBar>
</odin:toolBar>
<odin:editgrid property="grid1" autoFill="false"  topBarId="myToolBar" counting="true" grouping="true" groupCol="费用分组" width="784" height="250" title="费用明细信息" beforeedit="getRow" afteredit="queryExpItem1">
	<odin:gridJsonDataModel>	
		  <odin:gridDataCol name="check"/>	 
		  
		  <odin:gridDataCol name="eke009" /> 
		  <odin:gridDataCol name="aka020" /> 
	      <odin:gridDataCol  name="ake001"/>
	      <odin:gridDataCol name="aka063"/>    
		  <odin:gridDataCol name="aka074"/>
	      <odin:gridDataCol name="aka070" />
		  <odin:gridDataCol name="aka052" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069" type="float" />
		  <odin:gridDataCol name="zfbl" type="float"/>
		  <odin:gridDataCol name="zffy" type="float" />
		  
		  
		  <odin:gridDataCol name="aae013"  /> 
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
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="eke056" />
		  <odin:gridDataCol name="aaz213" />	
		  <odin:gridDataCol name="ff" />		   
		  <odin:gridDataCol name="费用分组" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
		<odin:gridRowNumColumn />	
		  <odin:gridColumn header="选择" width="40" dataIndex="check" editor="checkbox" edited="true"/>  
		  
          <odin:gridColumn header="发票号" dataIndex="eke009" edited="true"  editor="text" width="90" selectOnFocus="true" /> 
		  <odin:gridColumn header="项目名称" minChars="2" dataIndex="aka020" hideTrigger="true" onSelect="getMedicineById1"
		   tpl="medicineSearchCandidateTpl" pageSize="5" store="myDataStore" displayField="ake002"
		  	 editor="select" edited="true" upperOrLower="1" width="200"/>
		  <odin:gridColumn header="中心编码"  dataIndex="ake001"  width="100"/>
		  <odin:gridColumn header="费用类别"  dataIndex="aka063"  editor="select"  edited="false" codeType="aka063"  width="60"/> 
		  <odin:gridColumn header="规格"   hidden="true" dataIndex="aka074" width="60"/>
		  <odin:gridColumn header="剂型"   hidden="true" dataIndex="aka070" width="60"/>
		  <odin:gridColumn header="单位"   hidden="true" dataIndex="aka052" width="60"/>
		  <odin:gridColumn header="单价" selectOnFocus="true" dataIndex="aka068" editor="number" width="60"/>
		  <odin:gridColumn header="数量" selectOnFocus="true" dataIndex="akc226" editor="number" width="60"/>
		  <odin:gridColumn header="金额"  countType="sum" editor="number" edited="false" dataIndex="aae019" width="100"/>
		  <odin:gridColumn hidden="true" header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn header="自付比例" dataIndex="zfbl" width="60"/>
		  <odin:gridColumn header="金额" dataIndex="zffy" hidden="true" editor="number" edited="false" countType="sum" width="60"/> 
		  <odin:gridColumn header="自付金额" dataIndex="eke022"  countType="sum"  editor="number" edited="false" width="100"  />
		  
		  
		     
		  <odin:gridColumn header="备注" dataIndex="aae013"    edited="true"  editor="text" width="120"/>
		  <odin:gridColumn hidden="true" dataIndex="eke023"/>
		  <odin:gridColumn hidden="true" dataIndex="eke024"/>
		  <odin:gridColumn hidden="true" header="目录ID" dataIndex="aaz231"/>
		  <odin:gridColumn hidden="true" header="发票" dataIndex="aka063"/>
		  <odin:gridColumn hidden="true" header="收费等级" dataIndex="aka065"/>
		  <odin:gridColumn hidden="true" header="目录类别" dataIndex="ake003"/>
		  <odin:gridColumn hidden="true" header="限制标志" dataIndex="eke010" editor="select" codeType="EKE010" width="80"/>
		  <odin:gridColumn hidden="true" header="单价限额" dataIndex="djxe" editor="number" width="80"/>
		  <odin:gridColumn hidden="true" header="费用发生日期" dataIndex="ake007" edited="true" editor="number" width="100"/>
		  <odin:gridColumn hidden="true" header="自付金额" dataIndex="akc228"/>
		  <odin:gridColumn hidden="true" header="超限价自付金额" dataIndex="akc268"/>
		  <odin:gridColumn hidden="true" dataIndex="ff"/> 
		  <odin:gridColumn hidden="true" dataIndex="eke057"/>
		  <odin:gridColumn hidden="true" dataIndex="eke056"/>
		  <odin:gridColumn hidden="true" header="明细ID" dataIndex="aaz213"/>
		  <odin:gridColumn hidden="true" dataIndex="费用分组" isLast="true"/>
	</odin:gridColumnModel>
    <odin:gridJsonData>
 		{
        	data:[]
    	}				
	</odin:gridJsonData>		
	</odin:editgrid>
	
	<div id="test1">
		<table border="0" id="myform1" align="center" width="96%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			<tr>	    
				<odin:textEdit property="akc264" label="总费用" readonly="true" size="18"/>	
				<odin:textEdit property="eke060" label="乙类自负" readonly="true" size="18"/>	
				<odin:textEdit property="akc253" label="自费费用" readonly="true" size="18"/>	
				<odin:textEdit property="eke020" label="转院自费" readonly="true" size="18"/>
			</tr>
			<tr> 
				<odin:textEdit property="akb081" label="可报费用" readonly="true" size="18"/>	
				<odin:textEdit property="aka151" label="起付线" readonly="true" size="18"/>	
				<odin:textEdit property="ake034" label="当年账户" readonly="true" size="18"/>
				<odin:textEdit property="ake036" label="历年账户" readonly="true" size="18"/>				   		     
			</tr>
			<tr>	
				<odin:textEdit property="ake039" label="统筹基金" readonly="true" size="18"/>	
				<odin:textEdit property="ake035" label="公务员补助" readonly="true" size="18"/>	
				<odin:textEdit property="ake026" label="单位补助" readonly="true" size="18"/>	
				<odin:textEdit property="ake032" label="二乙基金" readonly="true" size="18"/>
			</tr>
			<tr> 
				<odin:textEdit property="eke024" label="劳模基金" readonly="true" size="18"/>	
				<odin:textEdit property="ake043" label="离休基金" readonly="true" size="18"/>		
				<odin:textEdit property="ekb066" label="自费现金" readonly="true" size="18"/> 
				<odin:textEdit property="ekb065" label="自负现金" readonly="true" size="18"/>	 
			</tr>
			<tr> 	
				<odin:textEdit property="eke048" label="残联基金" readonly="true" size="18"/> 
				<odin:textEdit property="eke046" label="民政优抚" readonly="true" size="18"/>	
				<odin:textEdit property="eke045" label="民政救助" readonly="true" size="18"/>	
				<odin:textEdit property="eke133" label="大病保险" readonly="true" size="18"/>
			</tr>
			<tr> 
				<odin:textEdit property="akb067" label="现金支付" readonly="true" size="18"/>	  		     
				<odin:textEdit property="sbzf" label="社保支付" readonly="true"  size="18"/>	
				<odin:textEdit property="ake029" label="补充支付" readonly="true" size="18"/>
				<odin:textEdit property="ake046" label="共济支付" readonly="true" size="18"/>	  	     		        		     
			</tr>
		</table>
	</div>
	
	<table width="100%"><tr><td align="center">
	<odin:groupBoxNew title="计算结果" contentEl="test1" property="mygroupBox"></odin:groupBoxNew>	
	</td></tr></table>
	
	<odin:gridSelectColJs name="eke034" codeType="EKE034"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eka014" codeType="EKA014"></odin:gridSelectColJs>
	<odin:grid property="grid2" title="分段信息" width="778" height="200" autoFill="false">
		<odin:gridJsonDataModel>
	      <odin:gridDataCol name="eke034" />
		  <odin:gridDataCol name="eka014" />
		  <odin:gridDataCol name="eke031" type="float"/>
		  <odin:gridDataCol name="AAE185" type="float"/>
		  <odin:gridDataCol name="eke032" type="float"/>
		  <odin:gridDataCol name="grzf" type="float"/>
		  <odin:gridDataCol name="grzfu" type="float"/>
		  <odin:gridDataCol name="aae013" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  header="分段名" codeType="EKE034" editor="select" dataIndex="eke034" width="80"/>
		  <odin:gridColumn  header="基金类型" codeType="EKA014" editor="select" dataIndex="eka014" width="80"/>
		  <odin:gridColumn  header="进入额度"  dataIndex="eke031" width="80"/>
		  <odin:gridColumn  header="支付比例"  dataIndex="aae185" width="80"/>
		  <odin:gridColumn  header="支付金额"  dataIndex="eke032" width="80"/>
		  <odin:gridColumn  header="个人自费"  dataIndex="grzf" width="80"/>
		  <odin:gridColumn  header="个人自付"  dataIndex="grzfu"  width="80"/>
		  <odin:gridColumn  header="计算公式" dataIndex="aae013" width="300" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
 			{
        		data:[]
    		}				
		</odin:gridJsonData>		
	</odin:grid>
</odin:form>
<script>
	Ext.onReady(function(){
		 setTimeout(Ext.getCmp('grid2').hide(),100);
	});
</script>
<script>
	Ext.onReady(function(){
		 setTimeout(Ext.getCmp('mygroupBox').hide(),100);
	});
</script>
<script>
Ext.onReady(function(){
	document.all.tzflag.value='0';
	document.all.aac001.value='<%=request.getParameter("aac001")%>';
	document.all.aaz217.value='<%=request.getParameter("aaz217")%>';
	document.all.aaz218.value='<%=request.getParameter("aaz218")%>';
	document.all.eae020.value='<%=request.getParameter("eae020")%>';
    var aac001=document.all.aac001.value;
    if(aac001!=null&&aac001!="null"&&aac001!=""){
    	document.all.tzflag.value='1';
		odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
		                   {'personId':aac001},
		                   intelligentSearch_setPersonDetails,
		                   null);
	}
	var aaz217=document.all.aaz217.value;
	if(aaz217!=null&&aaz217!="null"&&aaz217!=""){
	    findRegInfo(aaz217,findRegInfoSuccess,null);
    }
    if(MDParam.param1=="0"){
		filter="aaa102 in('12','13','15','18','21','23','26','31','32','17','27','28' )";
		filter1=" aaa102 <>'9' ";
	}
    // 单统
	if(MDParam.param1=="25" ){
		filter=" aaa105 in('25' )";
		filter1=" aaa105 in('25' )";
	}
	if(MDParam.param1=="2" ){
		filter=" aaa102 in('12','21','32')";
		filter1="aaa102 <>'9' ";
	}
	odin.loadDataForSelectStore('aka130','AKA130',null,filter);
	odin.loadDataForSelectStore('ake013','AKE013',null,filter1);
});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

