<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>222身份维护</title>
<odin:head/>
<script type="text/javascript" src="chengxiangjubao.js"></script>
<script type="text/javascript" src="getAa02Stub.js"></script>
<script type="text/javascript" src="getac02Stub.js"></script>
<script type="text/javascript" src="geticn8Stub.js"></script>
<script type="text/javascript" src="icn8infoStub.js"></script>
<script type="text/javascript" src="getEac003Stub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>E</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar  text="修改"  handler="update" iconCls="iconToolBarBtnAdvanced"/>
	<odin:buttonForToolBar isLast="true" text="新增"  handler="save" iconCls="iconToolBarBtnAdd"/>
</odin:toolBar>

<tags:SysParam/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/chengxiangjubao/SaveAction.do?method=save" method="post">

<table width="100%" align="center">
		<tr>
			 <td>
			 <odin:groupBox title="录入信息" width="100%">
			  <table align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut/>
			      <tr> 
			   		<odin:select property="enc001" label="人员类别" required="true" codeType="ENC001" filter=" aaa105='1'"  />
	   			   	 <odin:textEdit property="aaa042" label="时间" maxlength="4"   required="true" size ='15' onchange="aae042()"/>
	   			    <odin:dateEdit property="aaa040beg" label="缴费起止年月" format="Ym" required="true" size ='15' onchange="beg(this)" />
	   			    <odin:dateEdit property="aaa040end" label="--"  format="Ym" required="true" size ='15' onchange="end(this)" /> 
			      </tr> 
			      <tr>
			      		<odin:textEdit property="enc110" label="档案编号" required="true"/>
			      </tr>   
			  </table>
			 </odin:groupBox>   
			 </td>
		 </tr>	 
		 
		 <odin:hidden property="aac001"/>
		 <odin:hidden property="aac006"/>
		 		 <odin:hidden property="enc001old"/>
		 		 <odin:hidden property="aaa040begold"/>
		 		 <odin:hidden property="aaa040endold"/>
		 <odin:hidden property="eac003"/>
		 <odin:hidden property="grzh"/>
		 <odin:hidden property="zfbt"/>
		 <odin:hidden property="jfbt"/>
		 <odin:hidden property="jfnx"/>
		 <odin:hidden property="jfys"/>
		 <odin:hidden property="flag"/>
	
		 <tr>
			<td>
			<odin:gridSelectColJs name="enc001" codeType="ENC001"></odin:gridSelectColJs>
			

		<odin:toolBar property="myToolBar">
			  <odin:separator />
			  <odin:fill></odin:fill>
			  <odin:separator />
			  <odin:buttonForToolBar text="计算" handler="doCount" iconCls="iconToolBarBtnCompute" isLast="true"></odin:buttonForToolBar>
			</odin:toolBar>
		
			   <odin:editgrid property="grid" title="个人信息"  topBarId="myToolBar" width="778" height="180" rowDbClick="doDbClick" autoFill="true">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="aac001" />
						<odin:gridDataCol name="enc001" />
						<odin:gridDataCol name="kssj"/>
						<odin:gridDataCol name="jssj"/>
						 <odin:gridDataCol name="jfnx"/>	
						<odin:gridDataCol name="grzh"/>
						<odin:gridDataCol name="zfbt" />
						<odin:gridDataCol name="jfbt" isLast = "true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
					  	<odin:gridRowNumColumn/>
					  	<odin:gridColumn header="人员ID" width="80" dataIndex="aac001"  hidden ="true"/>
					  	<odin:gridColumn header="人员类别" width="80" dataIndex="enc001" codeType="ENC001" editor="select" />	
					  	<odin:gridColumn header="缴费年限" width="50" dataIndex="jfnx" />
					  	<odin:gridColumn header="个人账户" width="80" dataIndex="grzh" />
					  	<odin:gridColumn header="政府补贴" width="80" dataIndex="zfbt" />
					  	<odin:gridColumn header="缴费年限补贴" width="80" dataIndex="jfbt" />
					  	<odin:gridColumn header="开始时间" width="80" dataIndex="kssj" />
					  	<odin:gridColumn header="结束时间" width="80" dataIndex="jssj" isLast = "true" />
					</odin:gridColumnModel>		
					<odin:gridJsonData>    
				        {
					        data:[]       
					    }
				    </odin:gridJsonData> 	
				</odin:editgrid>
				
				
				
		<odin:toolBar property="ToolBar">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="修改明细" isLast="true" iconCls="iconToolBarBtnCompute" handler="redocount" ></odin:buttonForToolBar>
	</odin:toolBar>
		<odin:editgrid property="grid2"   topBarId="ToolBar"       title="修改信息"   width="778" height="200"   autoFill="false"     >
		 <odin:gridJsonDataModel>
   				<odin:gridDataCol name="aac001" />
				<odin:gridDataCol name="enc001" />
				<odin:gridDataCol name="kssj"/>
				<odin:gridDataCol name="jssj"/>
				<odin:gridDataCol name="jfnx"/>	
				<odin:gridDataCol name="jfys" />
				<odin:gridDataCol name="grzh"/>
				<odin:gridDataCol name="zfbt" />
				<odin:gridDataCol name="jfbt" isLast = "true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />
						<odin:gridColumn header="人员ID" width="80" dataIndex="aac001"  hidden ="true"/>
					  	<odin:gridColumn header="人员类别" width="100" dataIndex="enc001" codeType="ENC001" editor="select"  edited="false"  />	
					  	<odin:gridColumn header="缴费年限" width="80" dataIndex="jfnx" />
					  	<odin:gridColumn header="缴费月数" width="80" dataIndex="jfys" hidden ="true"/>
					  	<odin:gridColumn header="个人账户" width="80" dataIndex="grzh" />
					  	<odin:gridColumn header="政府补贴" width="80" dataIndex="zfbt" />
					  	<odin:gridColumn header="缴费年限补贴" width="80" dataIndex="jfbt" />
					  	<odin:gridColumn header="开始时间" width="80" dataIndex="kssj" />
					  	<odin:gridColumn header="结束时间" width="80" dataIndex="jssj" isLast = "true" />
		</odin:gridColumnModel>
	<odin:gridJsonData>
        {
	        data:[]
	    }
	</odin:gridJsonData>  		
		</odin:editgrid>
	 
			</td>
		</tr>

</table>
</odin:form>
</odin:base>
</body>
</html>
<odin:MDParam></odin:MDParam>


