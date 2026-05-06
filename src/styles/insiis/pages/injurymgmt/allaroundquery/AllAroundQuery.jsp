<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤人员综合查询</title>
<odin:head/>

<script type="text/javascript" src="AllAroundQuery.js"></script>
<script type="text/javascript" src="loadBasicMessageStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>

<odin:hidden property="aac001"/><!-- 人员ID -->	

<odin:tab id="tab" width="100%" height="800" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="工伤定期支付人员信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="工伤认定登记信息" id="tab2"></odin:tabItem>
       <odin:tabItem title="工伤待遇核定信息" id="tab3"></odin:tabItem>
       <odin:tabItem title="工伤医疗费报销信息" id="tab4"></odin:tabItem>
       <odin:tabItem title="工伤待遇支付记录信息" id="tab5" isLast="true"></odin:tabItem>
   </odin:tabModel>
   <odin:tabCont itemIndex="tab1" className="">
       <tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
   	   <table width="98%" align="center" >      
		<tr>
			<td>
			   <odin:groupBox title="工伤基本信息" >
				   <table width="100%"  cellpadding="0" cellspacing="0" >
				   <odin:tabLayOut/>
				   	<tr> 
				    	<odin:numberEdit property="aaz127" label="工伤认定ID" readonly="true" />
				    	<odin:numberEdit property="eab001s" label="工伤单位编码" readonly="true" />
				    	<odin:textEdit property="aae044s" label="工伤单位名称" readonly="true" />
				    </tr>	
				   	<tr>
				   		<odin:dateEdit property="alc020" label="工伤发生时间" required="false" readonly="true" size="24"/> 
		   			 	<odin:select property="ala040" label="伤残等级" required="false" codeType="ala040" readonly="true" size="24"/> 
		   			 	<odin:select property="alc060" label="护理依赖等级" required="false" codeType="alc060" readonly="true" size="24"/>
				   	</tr>
				   	<tr>
				   		<odin:numberEdit property="elc001" label="平均缴费基数" readonly="true"/>
				   		<odin:textEdit property="aae013" label="备注" colspan="4" size="78" readonly="true" />
				   	</tr>
				   </table>
				</odin:groupBox>
			</td>
		</tr>
		   
		<tr>
			<td>
			   <odin:groupBox title="待遇核定信息" >
				   <table width="100%"  cellpadding="0" cellspacing="0" >
				   <odin:tabLayOut/>
				   	<tr> 
				    	
				    	<odin:numberEdit property="aaz159" label="参保关系ID" readonly="true" />
				    	<odin:numberEdit property="eab001" label="单位编码" readonly="true" />
				    	<odin:textEdit property="aae044" label="单位名称" readonly="true" />
				    </tr>	
				   
				   	<tr> 
				    	<odin:select property="aae116" label="待遇发放状态" codeType="aae116" readonly="true" size="24"/>
				    	<odin:select property="eae003" label="待遇类别" codeType="eae003" readonly="true" size="24"/>
				    	<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym" readonly="true" size="24"/>
				   	</tr>
				   </table>
				</odin:groupBox>
			</td>
		</tr>
		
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
				   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" filter="aaa102 in('11','12')" readonly="true" onchange="aae145Change" size="24"/>
				   						<td></td><td></td>
				   						<td></td><td></td>
				   					</tr>
				   				</table>
				   			</td>
				   	 	</tr>
				   	 
				   		<tr>
				   			<td>	
				   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
				   			 	<odin:tabLayOut/>
				   			 		<tr>
				   						<odin:select property="aae008" label="发放银行" codeType="aae008" readonly="true" size="24"/>
				   						<odin:textEdit property="aae010" label="银行帐号" readonly="true"/>
				   						<td></td><td></td>
				   					</tr>	
				   				</table>
				   			</td>
				   		</tr>
				
				   		<tr>
				   			<td>
				   		 		<table id="bbb" style="display: none;" cellpadding="0" cellspacing="0" width="100%" >
				   		 		<odin:tabLayOut/>
				   	 	 			<tr>
				   						<odin:textEdit property="eac014"label="收款人姓名" readonly="true" />
				   						<odin:textEdit property="eac015" label="收款人地址" readonly="true"/>
				   						<odin:numberEdit property="eac016" label="收款人邮编" readonly="true" />
				   					</tr>
				   				</table>
				   			</td>	
				   		</tr>
				   	
				   	</table>
				</odin:groupBox>
			</td>
		</tr>
		
	    <tr>
	      <td>	 
			<odin:editgrid property="list" title="" width="775" height="200" groupCol="hz" counting="true" grouping="true">
			<odin:gridDataModel>
				<odin:gridDataCol name="hz" />
		  		<odin:gridDataCol name="aaa036" />
		  		<odin:gridDataCol name="aaa037" />
		  		<odin:gridDataCol name="aae019" isLast="true" />
			</odin:gridDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
		  		<odin:gridColumn id="yes" header="待遇项目代码" width="230" dataIndex="aaa036" />
		  		<odin:gridColumn  header="待遇项目名称" dataIndex="aaa037"width="230" />  
		  		<odin:gridColumn  header="待遇金额" dataIndex="aae019" width="230" isLast="true" countType="sum" decimalPrecision="2" renderer="defaultSumRender" />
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
   </odin:tabCont>
   <odin:tabCont itemIndex="tab2" className="">		
   		<Iframe id="frame2" width="100%" height="100%" scrolling="auto" frameborder="0"></Iframe>	
   </odin:tabCont>
   <odin:tabCont itemIndex="tab3" className="">
   		<Iframe id="frame3" width="100%" height="100%" scrolling="auto" frameborder="0" ></Iframe>	
   </odin:tabCont>
   <odin:tabCont itemIndex="tab4" className="">
   		<Iframe id="frame4" width="100%" height="100%" scrolling="auto" frameborder="0" ></Iframe>	
   </odin:tabCont>
   <odin:tabCont itemIndex="tab5" className="">
   		<Iframe id="frame5" width="100%" height="100%" scrolling="auto" frameborder="0" ></Iframe>	
   </odin:tabCont>  
</odin:tab>   
<script>
Ext.onReady(function(){
	    document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    var aac001=document.all.aac001.value;
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }
	});
</script>

</odin:base>
</body>
</html>

