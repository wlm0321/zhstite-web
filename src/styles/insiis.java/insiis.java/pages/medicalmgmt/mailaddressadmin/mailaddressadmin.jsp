<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>邮寄地址/银行账户信息维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<script type="text/javascript" src="mailaddressadmin.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="修改<U>S</U>)" handler="onUpdate" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar text="新增<U>S</U>)" handler="onSave" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar text="删除<U>S</U>)" handler="onDel" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br><br>
<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>

<odin:form styleId="thisForm" action="/com/insigma/siis/local/module/medicalmgmt/mailaddressadmin/SaveAction.do?method=save" method="post">
<odin:hidden property="eae020"/>
<odin:hidden property="aae1451"/>
<odin:hidden property="akc021"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="eke100"/>
<odin:hidden property="eaz005"/>
<odin:hidden property="flag"/>
<odin:groupBox title="银行账号信息">
<table border="0" id="mytab1" align="center" width="98%"  cellpadding="0" cellspacing="0">
<tr>
	<td>
		<table cellpadding="0" cellspacing="0" width="100%">
		 	<odin:tabLayOut/>
			<tr>
				<odin:select property="aae145" label="支付方式" codeType="AAE145" value="51" required="true" onchange="aae145Change" editor="false" />
				<td></td><td></td>
				<td></td><td></td>
			</tr>
		</table>
	</td>
 	<odin:select property="aae100" codeType="AAE100" label="有效标志" editor="false" onchange="query" size="15"/>
 	<odin:select property="eaz050" codeType="EAZ050" label="属性"  value ='2' editor="false" onchange="shuxing" size="15"/>
 	<odin:select property="aae061" codeType="AAE061" label="默认账户" editor="false"  size="15" required="false"/>
</tr>
</table>
</odin:groupBox>
	<tr>
		<td>
		<table id="aaa" style="display: ;" cellpadding="0" cellspacing="0" width="100%">

			<tr>
				<td colspan="2">
					<table>
						<tr id="a1" >
							<odin:textEdit property="eaz049" label="开户银行名称" size="48" />
		 	    		</tr>
						<tr id="a2" >
							<odin:select property="aae008" codeType="AAE008" label="开户银行名称" size="44"/>
		 	    		</tr>
	 	    		</table>
 	    		</td>
 	    		<td>
 	    		
 	    		</td>
			</tr>
			<tr>
				<odin:textEdit property="aae009" label="&nbsp;账户户名" size="48" />
				<td></td>
				<odin:textEdit property="aae010" label="银行帐号" size="40" />
			</tr>
		</table>
		</td>
	</tr>
	<tr>
		<td>
		<table id="bbb" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
			<odin:tabLayOut />
			<tr>
				<odin:textEdit property="eac014" label="收款人姓名" size="21" />
				<odin:textEdit property="eac016" label="收款人邮政编码" maxlength="6" size="21" />
			</tr>
			<odin:textEdit property="eac015" label="收款人地址" size="73"  colspan="6"/>
		</table>
		</td>
	</tr>
<odin:gridSelectColJs name="aae145" codeType="aae145"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="eaz050" codeType="EAZ050"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae061" codeType="AAE061"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="aae011" codeType="AAE011"></odin:gridSelectColJs>
<odin:editgrid property="grid1" title="银行账号信息" width="775" height="200" rowDbClick="doDbClick"  
	autoFill="false" pageSize="20" isFirstLoadData="true" forceNoScroll="false" url="/common/pageQueryAction.do?method=query" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
	<odin:gridDataCol name="eke100" />
    <odin:gridDataCol name="aac001" />
    <odin:gridDataCol name="aae061" />
	<odin:gridDataCol name="eaz050" />
	<odin:gridDataCol name="aae145" />
	<odin:gridDataCol name="eae020" />
	<odin:gridDataCol name="akc021" />
	<odin:gridDataCol name="aae008" />
	<odin:gridDataCol name="aae011" />
	<odin:gridDataCol name="aae036" />
	<odin:gridDataCol name="aae010" />
	<odin:gridDataCol name="eaz049" />
	<odin:gridDataCol name="aae009" />
	<odin:gridDataCol name="eac014" />
	<odin:gridDataCol name="eac015" />
	<odin:gridDataCol name="eac016" isLast="true"/>
	
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	<odin:gridRowNumColumn />
  	<odin:gridColumn  header="医保人员账户id" dataIndex="eke100" width="100" hidden="true"          />
 	<odin:gridColumn  header="人员id" dataIndex="aac001" width="100" hidden="true"        />
 	<odin:gridColumn  header="默认账户" dataIndex="aae061" width="100" hidden="false"  codeType="AAE061" editor="select"       />
 	<odin:gridColumn  header="银行账号类型" dataIndex="eaz050" width="100"  editor="select"  edited="false"  />
 	<odin:gridColumn  header="支付方式      " dataIndex="aae145" width="100"  codeType="aae145" editor="select"  edited="false"  />
 	<odin:gridColumn  header="医保小险种类型" dataIndex="eae020" width="80"   hidden="true"   />
 	<odin:gridColumn  header="医疗人员类别  " dataIndex="akc021" width="80"   hidden="true"        />
 	<odin:gridColumn  header="开户银行名称  " dataIndex="eaz049" width="150"              />
 	<odin:gridColumn  header="银行行号      " dataIndex="aae008" hidden="true" width="100"              />
 	<odin:gridColumn  header="账户户名  " dataIndex="aae009" width="150"              />
 	<odin:gridColumn  header="经办人  " dataIndex="aae011" width="150"  codeType="AAE011" editor="select"    />
 	<odin:gridColumn  header="经办时间  " dataIndex="aae036" width="250"              />
 	<odin:gridColumn  header="银行帐号      " dataIndex="aae010" width="150"          />
 	<odin:gridColumn  header="收款人姓名    " dataIndex="eac014" width="80"              />
 	<odin:gridColumn  header="收款人地址    " dataIndex="eac015" width="180"              />
 	<odin:gridColumn  header="收款人邮政编码  " dataIndex="eac016" width="80" isLast="true"/>
 	
</odin:gridColumnModel>
<odin:gridJsonData>
			{
		        data:[]
		    }
</odin:gridJsonData>
</odin:editgrid>  
</odin:form>
<script>
Ext.onReady(function(){
	document.getElementById("a1").style.display="";
	document.getElementById("a2").style.display="";
	odin.setSelectValue("aae100","1");
	var aac001='<%=request.getParameter("aac001")%>';
	if(aac001!="null"&&aac001!=""){
		document.all.aac001.value=aac001;
		odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	}
	
	var filter="";
	var type='<%=request.getParameter("type")%>';
	if(type!="null"&&type!=""&&type=='25'){
		filter = " aaa102 in ('51') ";
   		document.getElementById("aaa").style.display="";
		document.getElementById("bbb").style.display="none";
		document.getElementById("a1").style.display="none";
		document.getElementById("a2").style.display="";
	}
	else{
		filter = " aaa102 in ('51','52') ";
	}
	odin.loadDataForSelectStore('aae145','AAE145',null,filter);
	//if(type!="null"&&type!=""&&type=='25'){
	//	odin.setSelectValue("aae145","51");
	//	odin.setSelectValue("eaz050","2");
	//}
		odin.setSelectValue("aae145","51");
		odin.setSelectValue("eaz050","2");
	var dto={};
		dto.eaz049=document.all.eaz049.value;
		dto.eke100=document.all.eke100.value;
		dto.aae009=document.all.aae009.value;
		dto.aae010=document.all.aae010.value;
		dto.eac014=document.all.eac014.value;
		dto.eac015=document.all.eac015.value;
		dto.eac016=document.all.eac016.value;
		
		dto.eaz050=document.all.eaz050.value;
		dto.aae008=document.all.aae008.value;
	window.returnValue=dto;
});
</script>
</odin:base>
</body>
</html>


