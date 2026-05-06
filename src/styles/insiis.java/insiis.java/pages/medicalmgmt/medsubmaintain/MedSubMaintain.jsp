<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<script type="text/javascript" src="medSubQuery1Stub.js"></script>
<script type="text/javascript" src="medSubQuery2Stub.js"></script>
<script type="text/javascript" src="MedSubMaintain.js"></script>
<script type="text/javascript" src="medSubQuery3Stub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medsubmaintain/SaveAction.do?method=save" method="post">
<odin:hidden property="ekz0081"/>
<odin:hidden property="ekz0082"/>
<odin:hidden property="ekz0083"/> 
<odin:hidden property="aaz2311"/>
<odin:hidden property="aaz2312"/>
<odin:hidden property="aaz2313"/>
<odin:hidden property="flag"/>
<odin:tab id="tab" width="100%" height='500'>
		   <odin:tabModel>
		       <odin:tabItem title="诊疗补助比例" id="tab1"></odin:tabItem>
		       <odin:tabItem title="药品补助比例" id="tab2"></odin:tabItem>
		       <odin:tabItem title="其他补助比例" id="tab3" isLast="true"></odin:tabItem>
		   </odin:tabModel>
		   
		   <odin:tabCont itemIndex="tab1">
		   	<odin:groupBox title="查询条件">
			<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
	   			<tr>
	     			<odin:textEdit property="ake001_1" label="项目编码" size="20" />
				   	<odin:textEdit property="ake002_1" label="项目名称" size="20" />
				   	<odin:textEdit property="aka020_1" label="拼音码" size="20" />
				   	<td></td>
				  </tr>
				  <tr>
				   	<odin:textEdit property="aka021_1" label="五笔码" size="20" />
					<td align="center"><odin:button text="查询" handler ="getInfo1" /></td>
				  </tr>
			</table>
			</odin:groupBox> 
		     <table><tr><td valign="top"><div id="gridDiv_grid1"></div></td></tr></table>
		    <odin:groupBox title="补助比例信息">
		       <table border="0" id="myform1" align="center" width="98%"  cellpadding="0" cellspacing="0">
	   			<tr>
	   				<odin:select property="aka1201" displayField="value" minChars="2" onchange="getInfo" url="/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/SearchMedicineAction.do?method=searchMedicine" pageSize="5" editor="true" tpl="odin.showValueAndFilterCodeFtl" hideTrigger="true" size="20" label="社保目录名称"></odin:select>
			   	 		<td align="left"><a href=javascript:openInfoQuery1();><font size="2">高级</font></a></td>
	     			<odin:textEdit property="eka0151" label="自负补助比例" size="20" />
				   	<odin:textEdit property="eka0161" label="进口自负补助比例" size="20" />
				  </tr>
				  <tr>
				  	<odin:textEdit property="eka0171" label="超额补助比例" size="20" />
				  	<td></td>
				   	<odin:dateEdit property="aae0301" label="开始日期" onkeydown="doTab(this)"  onblur="doTime(this)" size="17"/>
				   	<odin:dateEdit property="aae0311" label="终止日期" onkeydown="doTab(this)" onblur="doAae031(this)" size="17"/>
				  </tr>
				  <tr>
				  	<odin:textEdit property="eka0221" label="限制类补助比例" size="20" />
				  	<td></td>
				  </tr>
				</table>
		    </odin:groupBox>
		    <table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
			   <tr>
			    <td width="400"></td>
			    <td></td>
			    <td width="40"></td>
			    <td width="40"></td>
			    <td width="40"></td>   
			    <td width="40"></td>  
			    <td width="40"></td>
			    <td width="40"></td>
			    <td width="40"><odin:button text="新增" handler ="add1" /></td>
			    <td width="40"><odin:button text="保存" handler ="doSave1" /></td>
			   </tr>
			</table>
		   </odin:tabCont>
		   
		   <odin:tabCont itemIndex="tab2">
		   	<odin:groupBox title="查询条件">
			<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
	   			<tr>
	     			<odin:textEdit property="ake001_2" label="项目编码" size="20" />
				   	<odin:textEdit property="ake002_2" label="项目名称" size="20" />
				   	<odin:textEdit property="aka020_2" label="拼音码" size="20" />
				   	<td></td>
				  </tr>
				  <tr>

				   	<odin:textEdit property="aka021_2" label="五笔码" size="20" />
					<td align="center"><odin:button text="查询" handler ="getInfo2" /></td>
				  </tr>
			</table>
			</odin:groupBox>
		     <table><tr><td valign="top"><div id="gridDiv_grid2"></div></td></tr></table>
		     	<odin:groupBox title="补助比例信息">
		    	<table border="0" id="myform1" align="center" width="98%"  cellpadding="0" cellspacing="0">
	   			   <tr>
	   				<odin:select property="aka1202" displayField="value" minChars="2" onchange="getInfo" url="/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/SearchMedicineAction.do?method=searchMedicine" pageSize="5" editor="true" tpl="odin.showValueAndFilterCodeFtl" hideTrigger="true" size="20" label="社保目录名称"></odin:select>
			   	 		<td align="left"><a href=javascript:openInfoQuery2();><font size="2">高级</font></a></td>
	     			<odin:textEdit property="eka0152" label="自负补助比例" size="20" />
				   	<odin:textEdit property="eka0162" label="进口自负补助比例" size="20" />
				  </tr>
				  <tr>
				  	<odin:textEdit property="eka0172" label="超额补助比例" size="20" />
				  	<td></td>
				   	<odin:dateEdit property="aae0302" label="开始日期" onkeydown="doTab(this)"  onblur="doTime(this)" size="17"/>
				   	<odin:dateEdit property="aae0312" label="终止日期" onkeydown="doTab(this)" onblur="doAae031(this)" size="17"/>
				  </tr>
				  <tr>
				  	<odin:textEdit property="eka0222" label="限制类补助比例" size="20" />
				  	<td></td>
				  </tr>
				</table>
		    </odin:groupBox>
		    <table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
			   <tr>
			    <td width="400"></td>
			    <td></td>
			    <td width="40"></td>
			    <td width="40"></td>
			    <td width="40"></td>   
			    <td width="40"></td>  
			    <td width="40"></td>
			    <td width="40"></td>
			    <td width="40"><odin:button text="新增" handler ="add2" /></td>
			    <td width="40"><odin:button text="保存" handler ="doSave2" /></td>
			   </tr>
			</table>
		   </odin:tabCont>  
		   
		   <odin:tabCont itemIndex="tab3">
		     <table><tr><td valign="top"><div id="gridDiv_grid3"></div></td></tr></table>
		   		<odin:groupBox title="补助比例信息">
		    	<table border="0" id="myform1" align="center" width="98%"  cellpadding="0" cellspacing="0">
				     <tr>
				     <odin:textEdit property="aka1203" label="项目名称" readonly="true" size="20" />
				    <odin:textEdit property="eka012" label="补助比例" size="20" />
				   	<odin:dateEdit property="aae0303" label="开始日期" onkeydown="doTab(this)"  onblur="doTime(this)" size="17"/>
				   	<td colspan="1"></td>
				    </tr>
				    <tr>
				   	<odin:dateEdit property="aae0313" label="终止日期" onkeydown="doTab(this)" onblur="doAae031(this)" size="17"/>
				  </tr>
				</table>
		    </odin:groupBox>
		    <table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
			   <tr>
			    <td width="400"></td>
			    <td></td>
			    <td width="40"></td>
			    <td width="40"></td>
			    <td width="40"></td>
			    <td width="40"></td>  
			    <td width="40"></td>
			    <td width="40"></td>
			    <td width="40"><odin:button text="保存" handler ="doSave3" /></td>
			   </tr>
			</table>
		   </odin:tabCont> 

		</odin:tab>
 
		<odin:grid title="基本医疗明细信息" property="grid1" autoFill="false" rowDbClick="checkItem1" width="768" height="220" applyTo="gridDiv_grid1">
		<odin:gridDataModel>
		  <odin:gridDataCol name="ake0011" />
		  <odin:gridDataCol name="ekz0081" />
		  <odin:gridDataCol name="ake0021" /> 
		  <odin:gridDataCol name="eka0151" type="float" />
		  <odin:gridDataCol name="eka0161" type="float" />
		  <odin:gridDataCol name="eka0171" type="float" />
		  <odin:gridDataCol name="eka0221" type="float" />
		  <odin:gridDataCol name="aae0301" />
		  <odin:gridDataCol name="aae0311"  isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn/>
		  <odin:gridColumn  id="yfes" header="项目编码" dataIndex="ake0011" width="80"/>
		  <odin:gridColumn  header="" dataIndex="ekz0081" hidden="true" width="80"/>
		  <odin:gridColumn  header="项目名称" dataIndex="ake0021" width="100"/>
		  <odin:gridColumn  header="自负补助比例"  dataIndex="eka0151" width="100"/>
		  <odin:gridColumn  header="进口自负补助比例"  dataIndex="eka0161" width="100"/>
		  <odin:gridColumn  header="超额补助比例"  dataIndex="eka0171" width="80"/>
		  <odin:gridColumn  header="限制类补助比例"  dataIndex="eka0221" width="80"/>
		  <odin:gridColumn  header="开始日期"  dataIndex="aae0301" width="80" />
		  <odin:gridColumn  header="结束日期"  dataIndex="aae0311" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
						{
					        data:[]
					    }
		</odin:gridJsonData>		
		</odin:grid>

		<odin:grid property="grid2" title="基本医疗明细信息" autoFill="false" width="768" rowDbClick="checkItem2"  height="195" applyTo="gridDiv_grid2">
		<odin:gridDataModel>
		  <odin:gridDataCol name="ake0012" />
		  <odin:gridDataCol name="ekz0082" />
		  <odin:gridDataCol name="ake0022" />   
		  <odin:gridDataCol name="eka0152" type="float" />
		  <odin:gridDataCol name="eka0162" type="float" />
		  <odin:gridDataCol name="eka0172" type="float" />
		  <odin:gridDataCol name="eka0222" type="float" />
		  <odin:gridDataCol name="aae0302" />
		  <odin:gridDataCol name="aae0312"  isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn/>
		  <odin:gridColumn  id="yfes" header="项目编码" dataIndex="ake0012" width="80"/>
		  <odin:gridColumn  header="" dataIndex="ekz0082" hidden="true" width="80"/>
		  <odin:gridColumn  header="项目名称" dataIndex="ake0022" width="100"/>
		  <odin:gridColumn  header="自负补助比例"  dataIndex="eka0152" width="100"/>
		  <odin:gridColumn  header="进口自负补助比例"  dataIndex="eka0162" width="100"/>
		  <odin:gridColumn  header="超额补助比例"  dataIndex="eka0172" width="80"/>
		  <odin:gridColumn  header="限制类补助比例"  dataIndex="eka0222" width="80"/>
		  <odin:gridColumn  header="开始日期"  dataIndex="aae0302" width="80" />
		  <odin:gridColumn  header="结束日期"  dataIndex="aae0312" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
						{
					        data:[]
					    }
		</odin:gridJsonData>		
		</odin:grid>

		<odin:grid property="grid3" title="基本医疗明细信息" autoFill="false" width="768" rowDbClick="checkItem3" height="220" applyTo="gridDiv_grid3">
		<odin:gridDataModel>
		  <odin:gridDataCol name="ake0023" />
		  <odin:gridDataCol name="ekz0083" />
		  <odin:gridDataCol name="eka012" type="float" />
		  <odin:gridDataCol name="aae0303" />
		  <odin:gridDataCol name="aae0313" isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn/>
		  <odin:gridColumn  id="yfes" header="项目名称" dataIndex="ake0023" width="120"/>
		  <odin:gridColumn  header="" dataIndex="ekz0083" hidden="true" width="80"/>
		  <odin:gridColumn  header="补助比例" dataIndex="eka012" width="80"/>
		  <odin:gridColumn  header="开始日期"  dataIndex="aae0303" width="80" />
		  <odin:gridColumn  header="结束日期"  dataIndex="aae0313" width="80" isLast="true"/>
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
		getInfo3();
	});
</script>
</body>
</html>

