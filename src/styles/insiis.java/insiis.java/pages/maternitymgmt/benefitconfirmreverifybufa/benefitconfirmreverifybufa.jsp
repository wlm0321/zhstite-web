<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>生育待遇核定</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="benefitconfirmreverifybufa.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>
<script type="text/javascript" src="querySpouseinfoStub.js"></script>

<style >
#div1{
	width: 101%;
	height:100%;
	background:blue;  
	filter:alpha(opacity=30);  
	-moz-opacity:0.3; 
	opacity:0.3;  
	z-index:2;
	left:0px;
 	top:0px;
	position:absolute;
}
#div2{
 	position:absolute;
 	left:0px;
 	top:0px;
	z-index:1;
}
#div3{
	
	border-color: blue;
	border-style: solid;
	border-width: 1px;
	background:white;  
	filter:alpha(opacity=100);  
	-moz-opacity:1; 
	opacity:1;  
	z-index:2;
	left:0%;
	top:20%;
 	position:relative;
	z-index:3;
	text-align: center;
}
.aa{
	filter:alpha(opacity=100);  
	-moz-opacity:1; 
	opacity:1;  
	z-index:0;
 	position:relative;
	z-index:4;
}
</style>
</head>
<body>
<odin:base>
<div id="div1" style="display:none" >
	
</div>

<div id="div3" style="display:none" >
	<odin:toolBar property="myToolBar">
					<odin:fill></odin:fill>
					<odin:buttonForToolBar text="确定" handler="queding"   />
			 		<odin:buttonForToolBar text="取消" handler="quxiao"   isLast="true"  />				
	</odin:toolBar>
	<odin:gridSelectColJs name="amc026" codeType="AMC026"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="amc027" codeType="AMC027"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="amc030" codeType="AMC030"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz313" codeType="AAZ313"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="amc024" codeType="AMC024"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="amc031" codeType="AMC031"></odin:gridSelectColJs>	
	<odin:gridSelectColJs name="aka107" codeType="AKA107"></odin:gridSelectColJs>	
	<odin:gridSelectColJs name="aab019" codeType="AAB019"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac080" codeType="EAC080"></odin:gridSelectColJs>			
	<odin:gridWithPagingTool  property='grid1' title="选择待遇(若有两笔请分月补发)" height='355' topToolBar="myToolBar"
		width='789' pageSize='500'autoFill='false' url='/common/pageQueryAction.do?method=query'>
		<odin:gridJsonDataModel root='data' totalProperty='totalCount'>
			<odin:gridDataCol name='check' />
			<odin:gridDataCol name='aab001' />
			<odin:gridDataCol name='aab004' />
			<odin:gridDataCol name='aab019' />			
			<odin:gridDataCol name='aaz308' />
			<odin:gridDataCol name='aaz002' />
			<odin:gridDataCol name='aae002' />
			<odin:gridDataCol name='aac001' />
			<odin:gridDataCol name='aaz159' />
			<odin:gridDataCol name='aaz001' />
			<odin:gridDataCol name='aaz217' />
			<odin:gridDataCol name='amc026' />
			<odin:gridDataCol name='amc020' />
			<odin:gridDataCol name='amc021' />
			<odin:gridDataCol name='amc022' />
			<odin:gridDataCol name='amc028' />
			<odin:gridDataCol name='emc001' />
			<odin:gridDataCol name='eac079' />
			<odin:gridDataCol name='eac080' />
			<odin:gridDataCol name='eac081' />
			<odin:gridDataCol name='eac082' />
			<odin:gridDataCol name='emc002' />
			<odin:gridDataCol name='emc003' />
			<odin:gridDataCol name='eac046' />
			<odin:gridDataCol name='aae013' />
			<odin:gridDataCol name='prseno' />
			<odin:gridDataCol name='amc024' />
			<odin:gridDataCol name='aka107' />
			<odin:gridDataCol name='amc027' />
			<odin:gridDataCol name='amc030' />
			<odin:gridDataCol name='aaz313' />
			<odin:gridDataCol name='akb020' />
			<odin:gridDataCol name='amc031' isLast='true'  />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header='selectall' gridName='grid1' dataIndex='check' editor='checkbox' edited='true'/>
			<odin:gridColumn header='事件id' dataIndex='aaz308' hidden='true' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='业务日志id' dataIndex='aaz002' hidden='true' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='单位编码' dataIndex='aab001' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='单位名称' dataIndex='aab004' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='单位类型' dataIndex='aab019' width='80' edited='true' editor="select"  codeType="AAB019"  />
			<odin:gridColumn header='业务期' dataIndex='aae002' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='人员id' dataIndex='aac001' hidden='true' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='人员参保关系id' dataIndex='aaz159' hidden='true' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='单位id' dataIndex='aaz001' hidden='true' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='人员医疗就诊id' dataIndex='aaz217' hidden='true' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='生育津贴类别' dataIndex='amc026' width='80' editor="select"  codeType="AMC026" />
			<odin:gridColumn header='生育发生日期' dataIndex='amc020' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='生育证号' dataIndex='amc021' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='出生证号' dataIndex='amc022' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='胎儿数' dataIndex='amc028' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='前12个月平均缴费基数' dataIndex='emc001' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='配偶社保编号' dataIndex='eac079' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='配偶证件类型' dataIndex='eac080' width='80' editor="select"  codeType="EAC080" />
			<odin:gridColumn header='配偶证件号码' dataIndex='eac081' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='配偶姓名' dataIndex='eac082' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='准生证核发部门' dataIndex='emc002' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='发证日期' dataIndex='emc003' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='支付总额' dataIndex='eac046' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='备注' dataIndex='aae013' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='生育医疗类别' dataIndex='amc024' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='生育医疗费用结算类型' dataIndex='aka107' width='80'editor="select"  codeType="AKA107" />
			<odin:gridColumn header='晚育标志' dataIndex='amc027' width='80'  editor="select"  codeType="AMC027" />
			<odin:gridColumn header='是否符合计生政策' dataIndex='amc030' width='80'  editor="select"  codeType="AMC030" />
			<odin:gridColumn header='单位预算性质' dataIndex='aaz313' width='80' edited='true' editor="select"  codeType="TCQ001" />
			<odin:gridColumn header='医疗机构编号' dataIndex='akb020' width='80' editor='text' edited='true'  />
			<odin:gridColumn header='是否二孩及以上' dataIndex='amc031' width='80' edited='true' isLast='true' editor="select"  codeType="AMC031"  />
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{ 'totalCount':0, 'data':[] }
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
		
</div>
<div id="div2">
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true" fn="odin.openOpLogList"></odin:keyMapItem>
    <odin:keyMapItem key="R" alt="true" fn="cxdy"></odin:keyMapItem>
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
	<odin:buttonForToolBar text="重新选择待遇(<U>C</U>)"  handler="cxdy" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="计算(<U>C</U>)"  handler="calBenefit" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>	
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/maternitymgmt/benefitconfirmbufa/SaveAction.do?method=save" method="post">
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="rowId" /><!-- 行号 -->
<odin:hidden property="akc021" />
<odin:hidden property="eae020" /><!--医保小险种类型-->
<odin:hidden property="aac001"/>
<odin:hidden property="aaz002"/>
<odin:hidden property="aaz001"/>
<odin:hidden property="aaz159"/>
<odin:hidden property="aac004"/>
<odin:hidden property="aaz308"/>
<odin:hidden property="grid2Data"/>

<odin:groupBox title="生育待遇核定信息">
	<table border="0" align="center" width="100%"  cellpadding="0" cellspacing="0">
	 	<tr>
    		 <odin:textEdit property="aab001" label="单位编码"></odin:textEdit>
    		 <odin:textEdit property="aab004" label="单位名称"></odin:textEdit>
			 <odin:select property="aab019" codeType="aab019" label="单位类型" readonly="true"></odin:select>
  		</tr>
	  	<tr>
	     	<odin:select property="amc026" label="生育津贴类别" codeType = "amc026" required="true" /> 
	     	<odin:select property="amc024" label="生育医疗类别" codeType = "amc024" required="true" ></odin:select>
	     	<odin:select property="aaz313" label="单位预算性质" codeType = "tcq001" ></odin:select>
	     	                 
         	
	  	</tr>  
	  	<tr>
	  	<odin:dateEdit property="amc020" label="生育发生日期" required="true" />
	  		<odin:textEdit property="amc028" label="胎儿数"  value="1" required="true" /> 	   	 
	     	<odin:select property="amc030" codeType="amc030" label="符合计生政策" required="true" ></odin:select>
	     	
	     	
	     			    
	   	</tr>
	   	<tr>
	   	<odin:textEdit property="amc021" label="准生证号"/> 
	   		<odin:textEdit property="emc002" label="准生证核发部门"  />	
	     	<odin:dateEdit property="emc003" label="发证日期" onchange="emc003Change(this)" /> 
	   	 	
         					     
	   	</tr>
	   	<tr> 
	   	<odin:textEdit property="amc022" label="出生证号" /> 
	   		<odin:numberEdit property="emc001" label="月平均工资" required="true" />
	   		<odin:textIconEdit property="eac079" label="配偶社保编号" /> 
	     					     
	   	</tr>
	   	<tr>
	   	
	   	<odin:textEdit property="eac082" label="配偶姓名"  required="false"/> 
	   		<odin:select property="eac080" label="配偶证件类型" codeType="AAA029" />
	   		<odin:textEdit property="eac081" label="配偶证件号码" />  
	   	
	     	
		</tr>	
		<tr>
			<odin:select property="amc031" codeType="AMC031" label="是否为二胎及以上" ></odin:select>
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
                 				
<table>
	<tr>
		<td colspan="2">	
		<odin:gridWithPagingTool  property='benefitList' title="已发待遇信息" height='130' 
		width='381' pageSize='500'autoFill='false' url='/common/pageQueryAction.do?method=query'>
		<odin:gridJsonDataModel root='data' totalProperty='totalCount'>
		  	<odin:gridDataCol name="aaa036" />
		  	<odin:gridDataCol name="aaa037" />   
		  	<odin:gridDataCol name="aae019"/>
		  	<odin:gridDataCol name="benefit2" type="float" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	<odin:gridColumn   header="待遇项目编码"  width ="110" dataIndex="aaa036" />
		  	<odin:gridColumn  header="待遇项目名称"  width ="150"  dataIndex="aaa037" />
		  	<odin:gridColumn  header="待遇金额"  width ="110"  dataIndex="aae019"  editor="text" edited="true"/>
		  	<odin:gridColumn  header="最大医疗报销金额"  width ="110"  dataIndex="benefit2" hidden="true" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{ 'totalCount':0, 'data':[] }
		</odin:gridJsonData>	
	</odin:gridWithPagingTool>
		</td>
		<td colspan="2">
		<odin:editgrid property="benefitList2"  beforeedit="doChange" afteredit="doChange1" title="补发待遇信息" width="381" height="130" autoFill="false" >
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
		</td>
	</tr>
	<tr>
		<odin:textEdit property="eac046s" label="上次支付总额"></odin:textEdit>
		<odin:textEdit property="eac046" label="本次支付总额"></odin:textEdit>
	</tr>
</table>

</odin:form>  
 </div> 	   	
</odin:base>
</body>
</html>


