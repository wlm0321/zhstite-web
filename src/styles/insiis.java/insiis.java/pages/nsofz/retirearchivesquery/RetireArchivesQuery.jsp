<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<script type="text/javascript" src="RetireArchivesQuery.js"></script>
<script type="text/javascript" src="retrieveArchivesStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退休综合查询</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<tags:BasicEmpInfo  onPersonSelected="retriveInfo" />
   		<odin:groupBox title="待遇信息">
   			<table align="center" width="100%">
 				<odin:tabLayOut/>
			   	<tr>
			   	 	<tags:BasicCorpInfoSimple  dispWidth="266" />
			     	<odin:select property="aae140" label="险种类型" codeType="aae140"   readonly="true" />
			   	</tr>
   				<tr> 
	   				<odin:select property="aic161"  codeType="aic161" label="离退休类别" readonly="true" />
     				<odin:dateEdit property="aic162" label="退休时间"   readonly="true"/> 
     				<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym"  readonly="true"/>   
   				</tr>
   				<tr>
   					<td colspan="2" align="right" >
   			 		<table>
   			 			<tr>
   			 				<td>
	   							<odin:textEdit property="aae201y" label="实际缴费月数"  width="60" readonly="true"/>
	   							<odin:textEdit property="aae201m" label="年"  width="60" readonly="true"/>
	   						</td>
	   						<td style="font:12px">月</td>
	   					</tr>
	   				</table>
	   				</td>
	   				<td colspan="2" align="right" >
   			 		<table>
   			 			<tr>
   			 				<td>
	   							<odin:textEdit property="aae200y" label="视同缴费月数"  width="60" readonly="true"/>
	   							<odin:textEdit property="aae200m" label="年"  width="60" readonly="true"/>
	   						</td>
	   						<td style="font:12px">月</td>
	   					</tr>
	   				</table>
	   				</td> 
	   				<td colspan="2" align="right" >
   			 		<table>
   			 			<tr>
   			 				<td>
	   							<odin:textEdit property="aae204y" label="特殊工种折算月数"  width="60" readonly="true"/>
	   							<odin:textEdit property="aae204m" label="年"  width="60" readonly="true"/>
	   						</td>
	   						<td style="font:12px">月</td>
	   					</tr>
	   				</table>
	   				</td>
   				</tr>
			   	<tr>
			   		<td colspan="2" align="right" >
   			 		<table>
   			 			<tr>
   			 				<td>
	   							<odin:textEdit property="aae203y" label="军龄折算月数"  width="60" readonly="true"/>
	   							<odin:textEdit property="aae203m" label="年"  width="60" readonly="true"/>
	   						</td>
	   						<td style="font:12px">月</td>
	   					</tr>
	   				</table>
	   				</td>
   	   				<odin:textEdit property="aic164" label="平均缴费工资指数" readonly="true"/>			   	   	      
			       	<odin:textEdit property="aic165" label="个人帐户储存额" readonly="true"/>       
			   	</tr>		   	
			   	<tr>    	   
			       	<odin:textEdit property="eic009" label="核定养老金" readonly="true"/> 
					<odin:select property="aae116" codeType="aae116" label="待遇发放状态" readonly="true"/>
					<odin:select property="eae035" codeType="eae035" label="经济发展补贴标志" readonly="true"/>
			   	</tr>
			   	<tr> 
			   		<odin:select property="eac048" codeType="eac048" label="低保标志" readonly="true"/>			   		
			       	<odin:dateEdit property="aac021" label="参加革命工作日期" readonly="true"/> 
			       	<odin:textEdit property="ekc008" label="医保基数" readonly="true"/>   				            
			   	</tr>
			   	<tr>
			   		<odin:select property="aaa154" label="荣誉级别" codeType="aaa154" readonly="true"/>
			   		<odin:select property="aaa152" label="军转级别" codeType="aaa152" readonly="true"/>
			   		<odin:select property="aac019" label="特殊工种类型" codeType="aac019" readonly="true"/>
			   	</tr>
			    <tr> 
			    	<odin:select property="aae145"  codeType="aae145" label="支付方式"  readonly="true"/>      
			       	<odin:select property="aae008"  codeType="aae008" label="发放银行" readonly="true"/> 
			       	<odin:textEdit property="aae010" label="银行账号" readonly="true"/>		       	
			   	</tr>
			   	<tr>
				 	<odin:textEdit property="eaz049" label="开户银行名称" readonly="true"/>
			   	 	<odin:textEdit property="aae009" label="银行账户名称" readonly="true"/>
			   	 	<odin:select property="eae028"  codeType="eae028" label="享受冷饮费标志"  readonly="true"/>				   	 					   	
			   	</tr>
			   	<tr>	
			   		<odin:textEdit property="eac014" label="收款人姓名" readonly="true"/>	 
			   		<odin:textEdit property="eac016" label="收款人邮编" readonly="true"/>  		
				   	<odin:textEdit property="eac015" label="收款人联系地址"  readonly="true"/>
			   	</tr>
			    <tr style="none">       
			       	<odin:hidden property="aae005" />
				   	<odin:hidden property="eac101" /> 	
				   	<odin:hidden property="aae006" />       	
			   	</tr>			   	
			   	<tr>
			   					   		
				   	<odin:textEdit property="aae013" label="备注" colspan="4" size="80" readonly="true"/>
			   	</tr>
			</table>
		</odin:groupBox>
		<odin:hidden property="aac001"/>
   		<odin:hidden property="ekc002"/>
   		<odin:hidden property="aic166"/>
   		<odin:hidden property="aic167"/>
<script>
	Ext.onReady(function(){		
		var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
</script>
</odin:base>
</body>
</html>

