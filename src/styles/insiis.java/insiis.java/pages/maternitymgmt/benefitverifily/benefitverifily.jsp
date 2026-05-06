<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>生育待遇津贴（联网）</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<odin:form action="/com/insigma/siis/local/module/maternitymgmt/benefitverifily/SaveAction.do?method=save" method="post">

 <script type="text/javascript" src="BenfitverifyQueryStub.js"></script>
<script type="text/javascript" src="selectStub.js"></script>
<script type="text/javascript" src="benefitverifily.js"></script>
<script type="text/javascript" src="count1Stub.js"></script>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>


<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="计算(<U>C</U>)"  handler="calBenefit" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="审核通过(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>	
</odin:toolBar>
<odin:hidden   property="aaz216"/><!--人员医疗结算ID-->
<odin:hidden   property="aaz218"/><!--人员医疗就诊id-->
<odin:hidden   property="aaz217"/><!--人员医疗就诊所在医疗机构id -->

<table width="100%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		   <tr>   
			 <tags:BasicPeopleInfoSimple />
			 <odin:textEdit property="aac003" label="姓名" /> 
			 <odin:textEdit property="aae135" label="身份证" />
			 <odin:hidden property="akc021"/>
			 <odin:hidden property="biaoji"/>
		   </tr> 
		   <tr>	
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="ake010_str" label="结算时间段" size="10" onchange="startDate(this)" />
 						<td>--</td>
 						<odin:dateEdit property="ake010_end" size="10" onchange="endDate(this)" />
					</tr>		
				</table>
			</td>	
			<td colspan="2"></td>     			
			<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		   </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	
		<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="aka130" codeType="AKA130"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="akc196" codeType="AMC024"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="amc026" codeType="AMC026"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="amc027" codeType="AMC027"></odin:gridSelectColJs>	
		<odin:editgrid property="grid1" width="780" height="360" autoFill="false" title="生育医疗费用信息"  rowDbClick="getOpsenoInfo">
		   <odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="aac001" />
		  <odin:gridDataCol name="aaz217" />
		  <odin:gridDataCol name="aaz218" />
		  <odin:gridDataCol name="eac001" />
		  <odin:gridDataCol name="aac003" /> 
		  <odin:gridDataCol name="aae135" /> 
		  <odin:gridDataCol name="akc021" /> 
		  <odin:gridDataCol name="akc196" />
		  <odin:gridDataCol name="amc028" />  
		  <odin:gridDataCol name="aka130" /> 
		  <odin:gridDataCol name="elc007" />
		  <odin:gridDataCol name="amc026" />
		  <odin:gridDataCol name="amc020" />
		  <odin:gridDataCol name="eac046" />
		  <odin:gridDataCol name="aaz001" />
		  <odin:gridDataCol name="aaz159" />
		  <odin:gridDataCol name="emc001" />
		  <odin:gridDataCol name="amc027" type="float" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		  <odin:gridColumn  header="选择" width="35" dataIndex="check" editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="75" edited="false"/>
		  <odin:gridColumn  hidden="true" header="人员ID" dataIndex="aac001" edited="false"></odin:gridColumn>
		  <odin:gridColumn  hidden="true" header="人员医疗就诊所在医疗机构ID" dataIndex="aaz217" edited="false"></odin:gridColumn>
		  <odin:gridColumn  hidden="true" header="人员就诊ID" dataIndex="aaz218" edited="false" width="80"></odin:gridColumn>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" width="55" edited="false"/>
		  <odin:gridColumn  header="身份证号码" dataIndex="aae135" width="125" edited="false"></odin:gridColumn>
          <odin:gridColumn  header="医疗待遇类别" editor="select" codeType="akc021" dataIndex="akc021" width="90" edited="false"/>
		  <odin:gridColumn  header="生育医疗类别" editor="select" codeType="amc024" dataIndex="akc196" width="90" edited="false"/>
		  <odin:gridColumn  header="胎儿数" dataIndex="amc028" width="40" edited="false"></odin:gridColumn>
		  <odin:gridColumn  hidden="true" header="报销类型" dataIndex="aka130" editor="select" edited="false" width="80" edited="false"/>
		  <odin:gridColumn  header="报销金额" dataIndex="elc007"   width="60" edited="false"/>
		  <odin:gridColumn  header="生育津贴类别" editor="select" codeType="amc026" dataIndex="amc026" width="80" edited="false"></odin:gridColumn>
		  <odin:gridColumn  hidden="true" header="生育时间" dataIndex="amc020" edited="false" width="20"></odin:gridColumn>
		  <odin:gridColumn  header="生育津贴" dataIndex="eac046"  width="60" edited="false"></odin:gridColumn>  
		  <odin:gridColumn  hidden="true"  header="单位ID" dataIndex="aaz001"  width="60" edited="false"></odin:gridColumn>  
		  <odin:gridColumn  hidden="true"  header="人员医疗就诊ID" dataIndex="aaz159"  width="60" edited="false"></odin:gridColumn>  
		  <odin:gridColumn  hidden="true"  header="缴费基数" dataIndex="emc001"  width="60" edited="false"></odin:gridColumn>  
		  <odin:gridColumn  header="晚育标志" editor="select" codeType="amc027" dataIndex="amc027" width="60" isLast="true"></odin:gridColumn>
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
	//	var date=new Date();
		//var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		//var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	//	var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		 document.all.ake010_str.value=SysParam.sysdate.format('Y-m-d');;
		 document.all.ake010_end.value=SysParam.sysdate.format('Y-m-d');;
		 select(queryExpMasterSuccess,null);
	});
    function queryExpMasterSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=true;
  			grid1Data[i].data.aac001=response.data[i].aac001;
  			grid1Data[i].data.aaz217=response.data[i].aaz217;
  			grid1Data[i].data.aaz218=response.data[i].aaz218;
  			grid1Data[i].data.eac001=response.data[i].eac001;
  			grid1Data[i].data.aac003=response.data[i].aac003;
  			grid1Data[i].data.aae135=response.data[i].aae135;
  			grid1Data[i].data.akc021=response.data[i].akc021;
  			grid1Data[i].data.akc196=response.data[i].akc196;
  			grid1Data[i].data.amc028=response.data[i].amc028;
  			grid1Data[i].data.aka130=response.data[i].aka130;
  			grid1Data[i].data.elc007=response.data[i].elc007;
  			grid1Data[i].data.amc020=response.data[i].amc020;
  			grid1Data[i].data.amc026=response.data[i].amc026;
  			grid1Data[i].data.aaz001=response.data[i].aaz001;
  			grid1Data[i].data.aaz159=response.data[i].aaz159;
  			grid1Data[i].data.eac046=0;
  		 	grid1Data[i].data.amc027="1";
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
</script>
</odin:base>
</body>
</html>
<tags:SysParam />

