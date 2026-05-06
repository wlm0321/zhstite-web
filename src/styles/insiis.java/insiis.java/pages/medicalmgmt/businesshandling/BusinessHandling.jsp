<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>合作医疗报销业务受理信息</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="BusinessHandling.js"></script>
<script type="text/javascript" src="queryQualificationStub.js"></script>
<script type="text/javascript" src="getAddressStub.js"></script>
<script type="text/javascript" src="getTelStub.js"></script>

<script type="text/javascript" src="getAae014ybStub.js"></script>
<script type="text/javascript" src="getEac101ybStub.js"></script>
</head>
<body>
<odin:base> 
<br><table><tr><td height="8"></td></tr></table>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="P" alt="true"  fn="printInfo" ></odin:keyMapItem>
	<odin:keyMapItem key="Q" alt="true"  fn="queryInfo" ></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="saveInfo" isLast="true"></odin:keyMapItem>
	
</odin:keyMap>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar  />
	<odin:buttonForToolBar text="查询(<U>q</U>)" handler="queryInfo" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar text="新增(<U>S</U>)" handler="addInfo" iconCls="iconToolBarBtnAdd"  />	    
	<odin:buttonForToolBar text="删除(<U>d</U>)" handler="deleteInfo" iconCls="iconToolBarBtnRemove"  />
	<odin:buttonForToolBar text="更新(<U>u</U>)" handler="saveInfo" iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>

<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="clear" />

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/businesshandling/SaveAction.do?method=save" method="post">
<odin:groupBox title="业务受理信息" >
 <table cellspacing="4">
 	<tr>
	 	<odin:textEdit property="aae146" label="快递单号"  maxlength="16" size="18" onchange="queryaaz308()"/>
 			
 	<tr>
	 	<odin:dateEdit property="eae007" label="发票开始时间" required="true" size="15" onkeydown="doTab1(this)" onchange="time(this)"/> 
 	    <td colspan="2" >
	 	    <table>
	 	    <tr>
	 			<odin:dateEdit property="eae008" label="&nbsp;发票结束时间" required="true" size="15" onkeydown="doTab(this)" onchange="time3(this)" />
 				<odin:textEdit property="akc264" label="医疗费用总金额" required="true" maxlength="16" size="18"/>
 				<td> 
			<table id="div_table" style="display:block">		
			<tr>
				<td nowrap="nowrap" align=right><odin:checkbox property="ekz001s" label="意外伤害" onclick="selectekz001()" /></td>
			</tr>
	  	  	</table>      
     	</td>   	   	 
	       	</tr>
	       	</table>		
       	</td>
 	</tr>
 	<tr>
 	    <odin:select property="aka130" codeType="AKA130" label="报销类型" filter=" aaa105='25' " required="true" size="15" onchange="checkaka130()"/>
 	    <td colspan="2" >
 	    	<table>
 	    	<tr>
	 	    	<odin:select property="akb020" codeType="akb020" label="就诊医院" hideTrigger="true" minChars="2"  
	 	    		url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" 
	 	    		displayField="value" editor="true" tpl="odin.showValueAndFilterCodeFtl"  
	 	    		onchange="getInfo1" size="75" required="true" filter="aaa102='33040032005'" />
	       		<odin:textEdit property="gaoji1" label="&nbsp;<a href=javascript:openHospitalInfoCommonQuery();>高级</a>" width="0" />
       		</tr>
       		</table>
       	</td>
	</tr>
	<tr>
		<odin:select property="aae145" codeType="AAE145" label="支付方式" required="true" 
			editor="false" size="15" filter=" aaa105 in('25') " value="51" onchange="cl" />
		<td colspan="2" >
			<table>
	 	    <tr>
           		<odin:textEdit property="xgxx" label="&nbsp;相关信息" readonly="true" size="75" />
	    		<odin:textEdit property="gww" label="<a href=javascript:openMailAddressAdmin();>高级</a>" width="-1" />    
       		</tr>
       		</table>
       	</td>
	</tr>
	<tr>
 		<odin:textEdit property="aae004" label="申请人" maxlength="100"  size="18"/>
 	    <td colspan="2" >
	 	    <table>
	 	    <tr>
<!--		 		<odin:textEdit property="aae006" label="&nbsp;联系电话"  maxlength="100" size="18"/>-->
		 		<odin:textEdit property="aae005" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;申请人与参保人关系" maxlength="100" size="18" />
	       	</tr>
	       	</table>		
       	</td>		
	</tr>
 	<tr>
			<odin:numberEdit property="eac101" label="医保联系手机" />
			<odin:textEdit property="aae0142" label="医保其他联系电话" />
 	</tr>
 	<tr>
 	   <odin:dateEdit property="aae030" label="生效时间" format="Y-m-d" size="15" onkeydown="doTab1(this)"  />
 	   <odin:dateEdit property="aae031" label="&nbsp;失效时间" format="Y-m-d" size="15"  />
 	</tr>
 	<tr>
 		<odin:textarea property="aae013" label="备注" cols="113" maxlength="80" rows="3" colspan="4"/>
 	</tr>
 	<tr>
 	    <odin:hidden property="aac006" />
		<odin:hidden property="ekc001" />
		<odin:hidden property="aaz107" />
		<odin:hidden property="aae044" />
		<odin:hidden property="eac001" />
		<odin:hidden property="aac001" />
		<odin:hidden property="aac003" />
		<odin:hidden property="aac004" />
		<odin:hidden property="aae135" />
		<odin:hidden property="ekz001" />
		<odin:hidden property="eke100" />
		<odin:hidden property="eae020"/>
		<odin:hidden property="akc021" />
		<odin:hidden property="aaz308_bx19002" />
		<odin:hidden property="operatename" />
 	 </tr> 	
</table>
</odin:groupBox>

<div id="info">
<table cellspacing="4">
 	<tr>
 		<odin:textEdit property="aae0052" label="绑定手机" readonly="true"/>
 	</tr>
 	
</table>
</div>

<div id="basicinfo">
<table cellspacing="4">
 	<tr>
 		<odin:textEdit property="ake020" label="医疗费用申请单据" maxlength="100" required="true" value="0" size="18"/>
 		<odin:textEdit property="ake021" label="费用汇总清单" maxlength="100" required="true" value="0" size="18" />
 		<odin:textEdit property="ake022" label="病例及出院小结" maxlength="100" required="true" value="0" size="18"/>
 	</tr>
 	<tr>
 		<odin:textEdit property="ake023" label="医疗检查报告" maxlength="100" required="true" value="0" size="18" />
 		<odin:textEdit property="ake024" label="其他证明材料" maxlength="100" required="true" value="0" size="18"/>
 		<odin:textEdit property="ake025" label="申请人身份证明" maxlength="100" required="true" value="0" size="18"/>
 	</tr>
 	<tr>
 		<odin:textEdit property="ake026" label="授权转账卡折复印件" maxlength="100" required="true" value="0" size="18" />
 		<odin:textEdit property="ake027" label="其他材料" maxlength="100" value="0" required="true" size="18" />
 	</tr>
</table>
</div>
<odin:groupBoxNew contentEl="info" property="mygroupBox" title="其他部门共享信息" collapsible="true"/>
<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox1" title="申报材料(XX份)" collapsible="true"/>


<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="kc01grid" autoFill="false" title="已受理信息" rowDbClick="doDbClick" topToolBar="false"  
	url="/common/pageQueryAction.do?method=query" pageSize="15" width="768" height="320" >
<odin:gridJsonDataModel>
	<odin:gridDataCol name="costlist"/>
	<odin:gridDataCol name="printInfo"/>	 
	<odin:gridDataCol name="ekc001" />
	<odin:gridDataCol name="aac001" />
	<odin:gridDataCol name="eac001" />
	<odin:gridDataCol name="aae030" />
  	<odin:gridDataCol name="aae031" />
  	<odin:gridDataCol name="akc264" />
  	<odin:gridDataCol name="aka130" />
  	<odin:gridDataCol name="ekz001" />
  	<odin:gridDataCol name="aae044" />
  	<odin:gridDataCol name="aaz107" />
  	<odin:gridDataCol name="aac003" />
  	<odin:gridDataCol name="aae135" />
	<odin:gridDataCol name="aac004" />
	<odin:gridDataCol name="aae036" />
	<odin:gridDataCol name="aae004" />
	<odin:gridDataCol name="aae005" />
	<odin:gridDataCol name="aae006" />
	<odin:gridDataCol name="aae007" />
	<odin:gridDataCol name="ake020" />
	<odin:gridDataCol name="ake021" />
	<odin:gridDataCol name="ake022" />
	<odin:gridDataCol name="ake023" />
	<odin:gridDataCol name="ake024" />
	<odin:gridDataCol name="ake025" />
	<odin:gridDataCol name="ake026" />
	<odin:gridDataCol name="ake027" />
	<odin:gridDataCol name="eke100" />
	<odin:gridDataCol name="aae145" />
	<odin:gridDataCol name="xgxx" />
	<odin:gridDataCol name="aae013" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel >
	<odin:gridRowNumColumn />
   	<odin:gridColumn header="单据" dataIndex="costlist" renderer="costList" width="50" />
   	<odin:gridColumn header="申请表" dataIndex="printInfo" renderer="printInfo" width="50" />
	<odin:gridColumn header="受理编号" dataIndex="ekc001" width="100"/>
	<odin:gridColumn header="社保编号" dataIndex="eac001" width="80"/>
	<odin:gridColumn header="人员ID" dataIndex="aac001" width="80" hidden="true" />
	<odin:gridColumn header="生效时间" dataIndex="aae030" width="80"/>
	<odin:gridColumn header="失效时间" dataIndex="aae031" width="80"  />
	<odin:gridColumn header="总金额" dataIndex="akc264" width="60" edited="false" />
	<odin:gridColumn header="报销类型" dataIndex="aka130" width="60" editor="select" edited="false" codeType="AKA130" />
	<odin:gridColumn header="意外伤害" dataIndex="ekz001" width="60" edited="false" />
	<odin:gridColumn header="就诊医院" dataIndex="aae044" width="120"/>
	<odin:gridColumn header="就诊医院ID" dataIndex="aaz107" hidden="true" />
	<odin:gridColumn header="姓名" dataIndex="aac003" width="60"/>
	<odin:gridColumn header="身份证" dataIndex="aae135" width="150"/>
	<odin:gridColumn header="性别" dataIndex="aac004" codeType="aac004" editor="select" edited="false"  width="34"/>
	<odin:gridColumn header="经办时间" dataIndex="aae036" width="80"/>
	<odin:gridColumn header="申请人" dataIndex="aae004" width="80" />
	<odin:gridColumn header="申请人与参保人关系" dataIndex="aae005" width="80" />
	<odin:gridColumn header="联系电话" dataIndex="aae006" width="80" />
	<odin:gridColumn header="联系信息" dataIndex="aae007" width="80" />
	<odin:gridColumn header="医疗费用申请单据" dataIndex="ake020" width="80" />
	<odin:gridColumn header="费用汇总清单" dataIndex="ake021" width="80" />
	<odin:gridColumn header="病例及出院小结" dataIndex="ake022" width="80" />
	<odin:gridColumn header="医疗检查报告" dataIndex="ake023" width="80" />
	<odin:gridColumn header="其他证明材料" dataIndex="ake024" width="80" />
	<odin:gridColumn header="申请人身份证明" dataIndex="ake025" width="80" />
	<odin:gridColumn header="授权转账卡折复印件" dataIndex="ake026" width="80" />
	<odin:gridColumn header="其他材料" dataIndex="ake027" width="80"  />
	<odin:gridColumn header="支付方式" dataIndex="aae145" width="80" hidden="true" />
	<odin:gridColumn header="银行账号ID" dataIndex="eke100" hidden="true" width="80" />
	<odin:gridColumn header="银行账号信息" dataIndex="xgxx" hidden="true" width="80" />
	<odin:gridColumn header="备注" dataIndex="aae013" width="80" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>
</odin:gridWithPagingTool>
</odin:form>
<script>
Ext.onReady(function(){
	var nowDate=new Date();
	var abc=nowDate.format("Y-m-d");
	document.all.aae030.value=abc;
	var year=abc.substring(0,4);
	var m=Number(abc.substr(5,2))+1;
	document.all.aae031.value=new Date(year,m,0).format("Y-m-d");
	document.all.aac001.value='<%=request.getParameter("aac001")%>';
	var c= document.all.aac001.value;
	if(c!="null"&&c!=""){
		queryInfo();
	}
	var filter = "";
	if(MDParam.param1=="0"){
		filter="aaa102 in('12','13','15','18','21','23','26','31','32','17','27','28')";
	}
    // 单统
	if(MDParam.param1=="25" ){
		filter=" aaa105 in('25' ) and aaa102<>'53'";
	}
	if(MDParam.param1=="2" ){
		filter=" aaa102 in('12','21','32')";
	}
	odin.loadDataForSelectStore('aka130','AKA130',null,filter);
});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>



