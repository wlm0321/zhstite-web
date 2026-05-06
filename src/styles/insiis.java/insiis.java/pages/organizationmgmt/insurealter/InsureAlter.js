//////////////获取单位相关险种信息///////////////
	function getOrgInfo(response){
	  var aaz001=response.data.aaz001;
	 if(aaz001!="")
	 	findOrgInfo(aaz001,getOrgInfoSuccess,getOrgInfoFail);
	         //checkOrgFund(aaz001,checkOrgFundSuccess,checkOrgFundFail,true,true);
	}
//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
		var rs=OrgIntelligentSearch();
		if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!="")
			getOrgInfo(rs);
	}
////////显示相关单位信息/////////////
function  getOrgInfoSuccess(response){
	document.all.aab030.value=response.data.aab030;//税号
	if(response.data.aab020!=null&&response.data.aab020!='')//经济类型
	{
		var f2="aaa102 = '"+response.data.aab020+"'";
	    odin.loadDataForSelectStore('aab020','AAB020',null,f2,true);
	    odin.setSelectValue("aab020",response.data.aab020);
	}
    odin.reSetSelectData('aab020','');
	if(response.data.aab023!=null&&response.data.aab023!='')//主管部门
	{
		var f4="aaa102 = '"+response.data.aab023+"'";
	    odin.loadDataForSelectStore('aab023','AAB023',null,f4,true);
	    odin.setSelectValue("aab023",response.data.aab023);
	}
    odin.reSetSelectData('aab023','');
	if(response.data.aab022!=null&&response.data.aab022!='')//所属行业
	{
		var f5="aaa102 = '"+response.data.aab022+"'";
	    odin.loadDataForSelectStore('aab022','AAB022',null,f5,true);
	    odin.setSelectValue("aab022",response.data.aab022);
	}
    odin.reSetSelectData('aab022','');
	if(response.data.eab014!=null&&response.data.eab014!='')//单位属性
	{
		var f3="aaa102 = '"+response.data.eab014+"'";
	    odin.loadDataForSelectStore('eab014','EAB014',null,f3,true);
	    odin.setSelectValue("eab014",response.data.eab014);
	}else{
		    odin.reSetSelectData('eab014','');
	}
	if(response.data.aab021!=null&&response.data.aab021!='')//隶属关系
	{
		var f6="aaa102 = '"+response.data.aab021+"'";
	    odin.loadDataForSelectStore('aab021','AAB021',null,f6,true);
	    odin.setSelectValue("aab021",response.data.aab021);
	}
    odin.reSetSelectData('aab021','');
	if(response.data.aab019!=null&&response.data.aab019!='')//单位类型
	{
		var f1="aaa102 = '"+response.data.aab019+"'";
		odin.loadDataForSelectStore('aab019','AAB019',null,f1,true);
	    odin.setSelectValue("aab019",response.data.aab019);
	}
	odin.reSetSelectData('aab019','');
	if(response.data.eab031!=null&&response.data.eab031!='')//双低标志
	{
		var f4="aaa102 = '"+response.data.eab031+"'";
	    odin.loadDataForSelectStore('eab031','EAB031',null,f4,true);
	    odin.setSelectValue("eab031",response.data.eab031);
	}
    odin.reSetSelectData('eab031','');
    document.all.aae005.value = response.data.aae005;///联系人电话
    /*
	var aae005=response.data.aae005.toString();
	var l=aae005.indexOf("-");
    if(l>-1)
    {
    	var l1=aae005.substring(0,l+1);
    	if(l1!=null&&l1!=''&&l1!='null')
    		document.all.aae005.value=l1;//区号
    	var l2=aae005.substring(l+1,aae005.length);
    	if(l2!=null&&l2!=''&&l2!='null')
    	{
    		l2=l2+l1;
    		document.all.aae005.value=l2;///联系人电话
    	}
    }
    */
	document.all.aaz001.value=response.data.aaz001;//组织ID
	
	Ext.getCmp('mygroupBox1').expand();
	var aaz001=document.all.aaz001.value;
	getAb02Info(aaz001,"0",getAb02InfoSuccess,null);
	//getAb02Info(aaz001,"1",getAb02_InfoSuccess,null);
}
function getOrgInfoFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}
////////////////显示单位相关可参保及续保险种信息/////////////////
function getAb02InfoSuccess(response){
     	var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		var aaz001=document.all.aaz001.value; 
  		if(response.data.length>0&&response!=null)
  		{
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			if(response.data[i].aaz040 > 0)
  			{
  				ab02Data[i].data.check=true;//原来已参保，并且仍可参保的默认选择
  				ab02Data[i].data.aae160="";
  			}
  			else
  			{
  			    ab02Data[i].data.check=false;//新参保的操作员手动勾选
  				ab02Data[i].data.aae160="新参保";
  			}
  			    
  			ab02Data[i].data.aaz040=response.data[i].aaz040;
  			ab02Data[i].data.aaz308=response.data[i].aaz308;
  			ab02Data[i].data.aaz001=response.data[i].aaz001;
  			ab02Data[i].data.aaa027=response.data[i].aaa027;
  			if(response.data[i].eaz132!=''&&response.data[i].eaz132!=null)
  				ab02Data[i].data.eaz132=response.data[i].eaz132;
  			else
  				ab02Data[i].data.eaz132=1;
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.aab033=response.data[i].aab033;
  			
  			var date=SysParam.opym.toString();
  			var day=response.data[i].aab050.toString();//参保日期
  			 if(day == 0)
	             ab02Data[i].data.aab050=date.substring(0,4)+"-"+date.substring(4,6);
	         else
	              ab02Data[i].data.aab050=day.substring(0,4)+"-"+day.substring(4,6);
	              
	        var day1=response.data[i].aae030.toString();//开始日期
  			if(day1 == 0)
	             ab02Data[i].data.aae030=date.substring(0,4)+"-"+date.substring(4,6);
	        else
	             ab02Data[i].data.aae030=day1.substring(0,4)+"-"+day1.substring(4,6);
	             
  			ab02Data[i].data.aab051=response.data[i].aab051;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.ezd001=response.data[i].ezd001;
  			ab02Data[i].data.eaa018=response.data[i].eaa018;
  			ab02Data[i].data.eac086=response.data[i].eac086;
  			ab02Data[i].data.eaz138=response.data[i].eaz138;

  			ab02Data[i].data.aae035=date.substring(0,4)+"-"+date.substring(4,6);//变更日期
  			ab02Data[i].data.aae160="险种变更";//变更原因
  		}
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
  		}
    var data = odin.ext.getCmp('ab02').store.data;
    for(var i=0;i<data.length;i++)
    {
    	var eaz138=data.itemAt(i).get('eaz138');
    	var check=data.itemAt(i).get('check');
    	if(eaz138!=null&&eaz138!=''&&check==true)
  			checkInsure(i);
    }
}   
////////////////显示单位相关要终止的险种信息/////////////////
function getAb02_InfoSuccess(response){
     	var ab02_Store=Ext.getCmp("ab02_").store;
  		var ab02_Data=new Array(response.data.length);
  		var aaz001=document.all.aaz001.value; 
  		if(response.data.length>0&&response!=null)
  		{
  		for(var i=0;i<response.data.length;i++){
  			ab02_Data[i]=new Ext.data.Record({});
  			
  			ab02_Data[i].data.check=false;
  			ab02_Data[i].data.aaz040_=response.data[i].aaz040;
  			ab02_Data[i].data.aaz308_=response.data[i].aaz308;
  			ab02_Data[i].data.aaz001_=response.data[i].aaz001;
  			ab02_Data[i].data.aaa027_=response.data[i].aaa027;
  			ab02_Data[i].data.eaz132_=response.data[i].eaz132;
  			ab02_Data[i].data.aae140_=response.data[i].aae140;
  			ab02_Data[i].data.aab033_=response.data[i].aab033;
  			var day=response.data[i].aab050.toString();//参保日期
	        	ab02_Data[i].data.aab050_=day.substring(0,4)+"-"+day.substring(4,6);
	        var day1=response.data[i].aae030.toString();//开始日期
	        	ab02_Data[i].data.aae030_=day1.substring(0,4)+"-"+day1.substring(4,6);
  			ab02_Data[i].data.aab051_=response.data[i].aab051;
  			ab02_Data[i].data.aaz289_=response.data[i].aaz289;
  			ab02_Data[i].data.ezd001_=response.data[i].ezd001;
  			ab02_Data[i].data.eaa018_=response.data[i].eaa018;
  			ab02_Data[i].data.eac086_=response.data[i].eac086;
  			var date=SysParam.opym.toString();
  			ab02_Data[i].data.aae035_=date.substring(0,4)+"-"+date.substring(4,6);;//变更日期
  			//变更原因
  			if(response.data[i].ezd001 == 10)
  			   ab02_Data[i].data.aae160_="不符合单位双低标志";
  			else
  			   ab02_Data[i].data.aae160_="相关险种规则不可用";
  		}
  		ab02_Store.removeAll();
  		ab02_Store.add(ab02_Data);
  		}
}
	function checkInsures(row)
	{
  		document.all.row.value=row;
  		var data = odin.ext.getCmp('ab02').store.data;
  		if(data.itemAt(row).get('check')==false&&data.itemAt(row).get('aaz040')>0)//如果终止险种
  		{
  			var aaz289 = data.itemAt(row).get('aaz289');
  			insureterminate(aaz289);
  		}
  		if(data.itemAt(row).get('aae140')=='20'||data.itemAt(row).get('aae140')=='21')
  			checkInsure(row);
	}
  	//////////险种关联////////////
  	function checkInsure(row)
  	{
  		var data = odin.ext.getCmp('ab02').store.data;
  		var eaz138=data.itemAt(row).get('eaz138');
  		var check=data.itemAt(row).get('check');
  		var array;
  		var num=0;
  		var total=0;
  		var a=new Array();
		if(eaz138!=null && eaz138!=''){
			array = eaz138.split(',');
			for(var i=0;i<data.length;i++){
				for(var j=0;j<array.length;j++){
					if(array[j]==data.itemAt(i).get('aaz289')){
						if(data.itemAt(i).get('check')==true)
							num++;
						a[total]=i;
						total++;
					}
				}
			}
			if(check==true&&num>0){
				return false;
			}
			else{
				for(var k=0;k<=total;k++){
					judgecheck(a[k]);
				}
			}
		}
  	}
  	function judgecheck(row)
  	{
  		var data = odin.ext.getCmp('ab02').store.data;
  		var eaz138=data.itemAt(row).get('eaz138');
  		var array;
  		var check;
  		var num=0;
  		if(eaz138!=null && eaz138!=''){
			array = eaz138.split(',');
			for(var i=0;i<data.length;i++){
				aaz289=data.itemAt(i).get('aaz289');
				check=data.itemAt(i).get('check');
				for(var j=0;j<array.length;j++){
					if(array[j]==aaz289&&check==true)
						num++;
				}
  			}
  			if(num>0)
  				data.itemAt(row).set('check',true);
  			else
  				data.itemAt(row).set('check',false);
  		}
  		else
  			data.itemAt(row).set('check',check);
  	}
////////////////有基本医疗就要有补充医疗，有补充医疗就要有基本医疗//////////////
/*
  	function checkInsures(row)
  	{
  		var data = odin.ext.getCmp('ab02').store.data;
  		var basic_tong=0;//记录已勾选的基本医疗-统帐的数目
  		var basic_dan=0;//记录已勾选的基本医疗-单统的数目
  		var basic_zhiguan_y=0;//记录已勾选的基本医疗-直管建账的数目
  		var basic_zhiguan_n=0;//记录已勾选的基本医疗-直管不建账的数目
  		var added_tong=0;//0表示补充医疗-统帐未勾选；1表示已选。
  		var added_dan=0;//0表示补充医疗-单统未勾选；1表示已选。
  		var added_zhiguan_y=0;//0表示补充医疗-直管建账未勾选；1表示已选。
  		var added_zhiguan_n=0;//0表示补充医疗-直管不建账未勾选；1表示已选。
  		var row_tong=null;
  		var row_dan=null;
  		var row_zhiguan_y=null;
  		var row_zhiguan_n=null;
  		if((data.itemAt(row).get('aae140')=='20'||data.itemAt(row).get('aae140')=='21'))
  		{
  		for(var i=0;i<data.length;i++){
  			if(data.itemAt(i).get('aae140')=='20'&&data.itemAt(i).get('check')==true&&data.itemAt(i).get('aaz289')!='2011'){
  				if((data.itemAt(i).get('aaz289')>='2006'&&data.itemAt(i).get('aaz289')<='2008')||data.itemAt(i).get('aaz289')=='2003')
  					basic_dan++;//统计选中的基本医疗-单统的个数
  				else
  				{
  					if(data.itemAt(i).get('aaz289')>='2001'&&data.itemAt(i).get('aaz289')<='2005'&&data.itemAt(i).get('aaz289')!='2003')
  						basic_tong++;//统计选中的基本医疗-统帐的个数
  					else
  						if(data.itemAt(i).get('aaz289')=='2015')
  							basic_zhiguan_n++;//统计选中的基本医疗-直管不建账的个数
  						else
  							basic_zhiguan_y++;//统计选中的基本医疗-直管建账的个数
  				}
  			}
			if(data.itemAt(i).get('aae140')=='21'&&data.itemAt(i).get('aaz289')!='2012'){
				if(data.itemAt(i).get('aaz289')=='2102'){
					row_dan=i;
					if(data.itemAt(i).get('check')==true)
						added_dan=1;//补充医疗-单统已勾选
				}
				if(data.itemAt(i).get('aaz289')=='2103'){
					row_zhiguan_y=i;
					if(data.itemAt(i).get('check')==true)
						added_zhiguan_y=1;//补充医疗-直管建账已勾选
				}
				if(data.itemAt(i).get('aaz289')=='2105'){
					row_zhiguan_n=i;
					if(data.itemAt(i).get('check')==true)
						added_zhiguan_n=1;//补充医疗-直管不建账已勾选
				}
				if(data.itemAt(i).get('aaz289')=='2101'){
					row_tong=i;
					if(data.itemAt(i).get('check')==true)
						added_tong=1;//补充医疗-统帐已勾选
				}
			}
  		}
  		if(data.itemAt(row).get('aae140')=='20'){//如果操作的是基本医疗
  			if(row_tong!=null){
	  			if(basic_tong>0)//有选中的基本医疗-统帐,则要选中补充医疗-统帐
	  				data.itemAt(row_tong).set('check',true);
	  			else
	  				data.itemAt(row_tong).set('check',false);
  			}
  			if(row_dan!=null){
	  			if(basic_dan>0)//有选中的基本医疗-单统,则要选中补充医疗-单统
	  				data.itemAt(row_dan).set('check',true);
	  			else
	  				data.itemAt(row_dan).set('check',false);
  			}
  			if(row_zhiguan_y!=null){
	  			if(basic_zhiguan_y>0)//有选中的基本医疗-直管建账,则要选中补充医疗-直管建账
	  				data.itemAt(row_zhiguan_y).set('check',true);
	  			else
	  				data.itemAt(row_zhiguan_y).set('check',false);
  			}
  			if(row_zhiguan_n!=null){
	  			if(basic_zhiguan_n>0)//有选中的基本医疗-直管不建账,则要选中补充医疗-直管不建账
	  				data.itemAt(row_zhiguan_n).set('check',true);
	  			else
	  				data.itemAt(row_zhiguan_n).set('check',false);
  			}
  		}
  		if(data.itemAt(row).get('aae140')=='21'){//如果操作的是补充医疗
  			if(added_tong==1&&basic_tong==0&&row_tong!=null){//选中补充医疗-统帐，未选中基本医疗-统帐,则默认基本医疗-统帐全部选中
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
						if((data.itemAt(i).get('aaz289')>='2001'&&data.itemAt(i).get('aaz289')<='2005')&&data.itemAt(i).get('aaz289')!='2003')
							data.itemAt(i).set('check',true);
					}
  				}
  			}
  			if(added_tong==0&&basic_tong>0&&row_tong!=null){//未补充医疗-统帐，选中基本医疗-统帐,则默认基本医疗-统帐全部不选中
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
						if((data.itemAt(i).get('aaz289')>='2001'&&data.itemAt(i).get('aaz289')<='2005')&&data.itemAt(i).get('aaz289')!='2003')
							data.itemAt(i).set('check',false);
					}
  				}
  			}
  			if(added_dan==1&&basic_dan==0&&row_dan!=null)//选中补充医疗-单统，未选中基本医疗-单统,则默认基本医疗-单统全部选中
  			{
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
							if((data.itemAt(i).get('aaz289')>='2006'&&data.itemAt(i).get('aaz289')<='2008')||data.itemAt(i).get('aaz289')=='2003')
							data.itemAt(i).set('check',true);
  					}
  				}
  			}
  			if(added_dan==0&&basic_dan>0&&row_dan!=null)//未补充医疗-单统，选中基本医疗-单统,则默认基本医疗-单统全部不选中
  			{
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
							if((data.itemAt(i).get('aaz289')>='2006'&&data.itemAt(i).get('aaz289')<='2008')||data.itemAt(i).get('aaz289')=='2003')
  							data.itemAt(i).set('check',false);
  					}
  				}
  			}
  			if(added_zhiguan_y==1&&basic_zhiguan_y==0&&row_zhiguan_y!=null)//选中补充医疗-直管，未选中基本医疗-直管建账,则默认基本医疗-直管建账全部选中
  			{
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
						if(data.itemAt(i).get('aaz289')>='2009'&&data.itemAt(i).get('aaz289')<='2014'&&data.itemAt(i).get('aaz289')!='2011')
							data.itemAt(i).set('check',true);
  					}
  				}
  			}
  			if(added_zhiguan_y==0&&basic_zhiguan_y>0&&row_zhiguan_y!=null)//未选补充医疗-直管，选中基本医疗-直管建账,则默认基本医疗-直管建账全部不选中
  			{
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
						if(data.itemAt(i).get('aaz289')>='2009'&&data.itemAt(i).get('aaz289')<='2014'&&data.itemAt(i).get('aaz289')!='2011')
  							data.itemAt(i).set('check',false);
  					}
  				}
  			}
  			if(added_zhiguan_n==1&&basic_zhiguan_n==0&&row_zhiguan_n!=null)//选中补充医疗-直管，未选中基本医疗-直管不建账,则默认基本医疗-直管不建账全部选中
  			{
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
						if(data.itemAt(i).get('aaz289')=='2015')
							data.itemAt(i).set('check',true);
  					}
  				}
  			}
  			if(added_zhiguan_n==0&&basic_zhiguan_n>0&&row_zhiguan_n!=null)//未选补充医疗-直管，选中基本医疗-直管不建账,则默认基本医疗-直管不建账全部不选中
  			{
  				for(var i=0;i<data.length;i++){
					if(data.itemAt(i).get('aae140')=='20'){
						if(data.itemAt(i).get('aaz289')>='2015')
  							data.itemAt(i).set('check',false);
  					}
  				}
  			}
  		}
  		}
  	}
  	* */
  	function insureterminate(aaz289)
  	{
  		var aaz001 = document.all.aaz001.value;
  		checkinsureterminate(aaz001,aaz289,checkinsureterminateSuccfun,null);
  	}
  	function checkinsureterminateSuccfun(response)
  	{
  		var row = document.all.row.value;
  		row=parseInt(row)+1;
  		if(response.data){
  			alert('第'+row+'行险种存在在职缴费人员，无法终止');
  			var data = odin.ext.getCmp('ab02').store.data;
  			data.itemAt(row).set('check',true);
  		}
  			//odin.confirm('第'+row+'行险种被选择终止，若相关的人员若也默认终止缴费，请单击"确定";否则单击"取消"',doOtherForInsure,"提示");
  	}
  	function doOtherForInsure(btn)
  	{
  		var row = document.all.row.value;
  		var data = odin.ext.getCmp('ab02').store.data;
  		if(btn=="ok")
  			data.itemAt(row).set('check',false);
    	else
    		data.itemAt(row).set('check',true);
    	checkInsure(row);
  	}
  	/**
 * 判断险种是否可选
 * 1:如果是暂停缴费状态，不可选
 * 2：低保险种只有双低单位可选
 */
 /*
  function checkInsure(row)
  {
   var data = odin.ext.getCmp('ab02').store.data;
   var eab031 = document.all.eab031.value;
    if(data.itemAt(row).get('aab051')== 2 && data.itemAt(row).get('check')==true)//险种是否暂停缴费
    {
   	  alert("要恢复暂停状态的险种，请去'单位缴费暂停或恢复'页面");
   	  data.itemAt(row).set('check',false);
   	  return false;
   	}
   	if(eab031 == 0 && data.itemAt(row).get('ezd001')==10 && data.itemAt(row).get('check')==true)//是否双低单位
   	{
   	  alert("只有双低单位可以选择低保险种");
   	  data.itemAt(row).set('check',false);
   	  return false;
   	}
  }
  * */
  ///////全选时触发判断////////////
  /*
  function checkAllInsure()
  {
  	var data = odin.ext.getCmp('ab02').store.data;
  	var eab031 = document.all.eab031.value;
  	var m=n=0;
  	
  	for(var i=0;i<data.length;i++){
   	 if(data.itemAt(i).get('aab051')== 2 && data.itemAt(i).get('check')==true){//险种是否暂停缴费
   	   data.itemAt(i).set('check',false);
   	   m++;
   	   }
   	 if(eab031 == 0 && data.itemAt(i).get('ezd001')==10 && data.itemAt(i).get('check')==true){//是否双低单位
   	   data.itemAt(i).set('check',false);
   	   n++;
   	   }
    }
    if(m>0 && n>0){
    	 alert("要恢复暂停缴费的险种，请去'单位缴费暂停或恢复'页面/n只有双低单位才可以参保低保险种");
    	 return false;
    }
    if(m>0){
   	   	 alert("要恢复暂停缴费的险种，请去'单位缴费暂停或恢复'页面");
   	     return false;
    }
    if(n>0){
   	     alert("只有双低单位才可以参保低保险种");
   	     return false;
    }
  }
  * */
///////////保存更改的单位参保险种关系////////////
   function save(){
   	/*
   	if(changeDateFormat()==false)
   		return false;
   	}*/
//   	var myDate = new Date();
//
//	document.all.aae011.value=east;
//	document.all.aae036.value=myDate;
//   	
    odin.ext.getCmp('ab02').stopEditing();
    odin.getGridJsonData("ab02");
    odin.ext.getCmp('ab02_').stopEditing();
    odin.getGridJsonData("ab02_");
	odin.submit(document.findOrgInsureInfoForm, saveSuccess, saveFail);
   }
   function saveSuccess(){
    alert("保存成功");
    odin.reset();
   }
   function saveFail(response)
   {
   	odin.showErrorMessage(response);
   }
  	////////////清屏///////////////
 function clear(){
 odin.reset();
 }
 /////////////////更改时间格式//////////////
 function changeDateFormat(e)
 {
 	var date = SysParam.opym.toString();
   	var data = e.grid.store.data;
   	var column = e.column;//第几列
   	var row = e.row
 	var aae035=e.value;//变更后值
 	if(aae035!=""&&aae035!=null)
 	{
 	    aae035=aae035.replace(/\s|\-/g, "");//去掉所有空格及"-"
        if(aae035.length<6){
          alert("参保时间格式过短，手动输时正确的格式为『198410』！");
   	 	  data.itemAt(row).set('aae035',date.substr(0,4)+"-"+date.substr(4,2));
          return false;
        }
 	    aae035=aae035.toString().substr(0,6);
   	    if(aae035>date)
   	    {
   	 	 	alert("变更日期不能大于业务期");
   	 		data.itemAt(row).set('aae035',date.substr(0,4)+"-"+date.substr(4,2));
   	 		return false;
   	    }
   	    aae035=aae035.substr(0,4)+"-"+aae035.substr(4,2);
   	    data.itemAt(row).set('aae035',aae035);
   	    if(data.itemAt(row).get('aaz040')==0){
   	    	data.itemAt(row).set('aab050',aae035);
   	    	data.itemAt(row).set('aae030',aae035);
   	    }
 	}
 } 
  ///////////////////////过滤征缴费率////////////////////////
    var cancel;
    function filterAaz289(e){
        var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aae140 = rowData.get('aae140');
        var aab033 = rowData.get('aab033');
	    if(field == 'aaz289'){
           odin.loadDataForSelectStore('aaz289_filter','AAZ289',aae140,null);
        }
//        if(field == 'aab033'&& editFalg==true){
//           if(aab033!="0"){
//           	 e.cancel=true;
//           }
//        }
	    
    }	
    function doOther(){
      odin.reset();
    }
    function query(){}
    function compute(){}
    /*
    function checkOrgFundSuccess(response){
    	
    }
    var editFalg=false;
    function checkOrgFundFail(response){
    	editFalg=true;
    }
    */

