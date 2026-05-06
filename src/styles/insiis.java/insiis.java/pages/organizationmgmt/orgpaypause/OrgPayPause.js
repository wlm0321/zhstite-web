////////////保存单位缴费暂停或恢复信息////////////////
function save(){
	/*
   	if(changeDateFormat()==false)
   		return false;
   		* */
	var data = odin.ext.getCmp('ab02').store.data;
    odin.ext.getCmp('ab02').stopEditing();
    odin.getGridJsonData("ab02");
	odin.submit(document.OrgPayPauseForm, saveSuccess, null);
}
function saveSuccess(){
  odin.alert("保存成功",clear);
}
function clear(){
  odin.reset();
}
function getOrgInfo(){ 
 var aaz001=document.all.aaz001.value;
  if(aaz001!=""){
         findOrgInfo(aaz001,getOrgInfoSuccess,findOrgInfoFail);
	}
}
function findOrgInfoFail(response){
	odin.showErrorMessage(response);
	odin.reset();
}
////////显示相关单位信息/////////////
function  getOrgInfoSuccess(response){
    document.all.aab004.value=response.data.aab004;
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
	document.all.aae006.value=response.data.aae006;//单位地址
	document.all.aaz001.value=response.data.aaz001;//组织ID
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
	var aaz001=document.all.aaz001.value;
	var flag=document.all.flag.value;
	getOrgInsureInfo(aaz001,flag,getAb02InfoSuccess,getAb02InfoFail);
}
////////////////显示单位相关险种信息/////////////////
function getAb02InfoSuccess(response){
		var flag = document.all.flag.value;
     	var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		var aaz001=document.all.aaz001.value; 
  		if(response.data.length>0&&response!=null)
  		{
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check = false;
  			ab02Data[i].data.aaz040 = response.data[i].aaz040;
  			ab02Data[i].data.aaz308 = response.data[i].aaz308;
  			ab02Data[i].data.aaz001 = response.data[i].aaz001;
  			ab02Data[i].data.aaa027 = response.data[i].aaa027;
  			ab02Data[i].data.eaz132 = response.data[i].eaz132;
  			ab02Data[i].data.aae140 = response.data[i].aae140;
  			ab02Data[i].data.aab033 = response.data[i].aab033;
  			
  			var date=SysParam.opym.toString();
  			var day=response.data[i].aab050.toString();//参保日期
  			 if(day == 0)
	             ab02Data[i].data.aab050 = date.substr(0,4)+"-"+date.substr(4,2);
	         else
	             ab02Data[i].data.aab050 = day.substring(0,4)+"-"+day.substring(4,6);
	        var day1=response.data[i].aae030.toString();//开始日期
  			if(day1 == 0)
	             ab02Data[i].data.aae030 = date.substr(0,4)+"-"+date.substr(4,2);
	        else
	             ab02Data[i].data.aae030 = day1.substring(0,4)+"-"+day1.substring(4,6);
	            
  			ab02Data[i].data.aab051 = response.data[i].aab051;
  			ab02Data[i].data.aaz289 = response.data[i].aaz289;
  			ab02Data[i].data.ezd001 = response.data[i].ezd001;

  			ab02Data[i].data.aae035 = date.substr(0,4)+"-"+date.substr(4,2);//变更日期
  			if(flag==1)
  				ab02Data[i].data.aae160="暂停缴费";
  			else
  				ab02Data[i].data.aae160="恢复缴费";
  			ab02Data[i].data.eaa018 = response.data[i].eaa018;
  			ab02Data[i].data.eaz138 = response.data[i].eaz138;
  			ab02Data[i].data.eac086 = response.data[i].eac086;
  		}
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
  		}
  		/*
  		var data = odin.ext.getCmp('ab02').store.data;
    	for(var i=0;i<data.length;i++)
  		checkInsure(i);
  		* */
	} 
function getAb02InfoFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}
//////////////////////智能获取单位信息/////////////////////////////////
function orgSearch(){
    var rs=OrgIntelligentSearch();
   	getOrgInfo(rs);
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
 	}
 } 
   	//////////险种关联////////////
  	function checkInsure(row)
  	{
  		var data = odin.ext.getCmp('ab02').store.data;
  		var eaz138=data.itemAt(row).get('eaz138');
  		var check=data.itemAt(row).get('check');
		var aaz289;
  		var array;
		if(eaz138!=null && eaz138!=''){
			array = eaz138.split(',');
			for(var i=0;i<data.length;i++){
				aaz289=data.itemAt(i).get('aaz289');
				for(var j=0;j<array.length;j++){
					if(array[j]==aaz289)
						judgecheck(i);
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
  		var sum=0;
  		var num=0;
  		if(eaz138!=null && eaz138!=''){
			array = eaz138.split(',');
			for(var i=0;i<data.length;i++){
				aaz289=data.itemAt(i).get('aaz289');
				check=data.itemAt(i).get('check');
				for(var j=0;j<array.length;j++){
					if(array[j]==aaz289){
						sum++;
						if(check==true)
							num++;
					}
				}
  			}
  			if(num==sum)
  				data.itemAt(row).set('check',true);
  			else
  				data.itemAt(row).set('check',false);
  		}
  		else
  			data.itemAt(row).set('check',check);
  	}
////////////////有基本医疗就要有补充医疗，有补充医疗就要有基本医疗//////////////
/*
  	function checkInsure(row)
  	{
  		var data = odin.ext.getCmp('ab02').store.data;
  		var basic_tong=0;//记录未勾选的基本医疗-统帐的数目,不包括双缴双保
  		var basic_dan=0;//记录未勾选的基本医疗-单统的数目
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
	  			if(data.itemAt(i).get('aae140')=='20'&&data.itemAt(i).get('check')==false&&data.itemAt(i).get('aaz289')!='2011'){
  				if((data.itemAt(i).get('aaz289')>='2006'&&data.itemAt(i).get('aaz289')<='2008')||data.itemAt(i).get('aaz289')=='2003')
  					basic_dan++;//统计未选中的基本医疗-单统的个数
  				else
  				{
  					if(data.itemAt(i).get('aaz289')>='2001'&&data.itemAt(i).get('aaz289')<='2005'&&data.itemAt(i).get('aaz289')!='2003')
  						basic_tong++;//统计未选中的基本医疗-统帐的个数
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
		  			if(basic_tong==0)//基本医疗-统帐全选,则要选中补充医疗-统帐
		  				data.itemAt(row_tong).set('check',true);
		  			else
		  				data.itemAt(row_tong).set('check',false);
	  			}
	  			if(row_dan!=null){
		  			if(basic_dan==0)//基本医疗-单统全选,则要选中补充医疗-单统
		  				data.itemAt(row_dan).set('check',true);
		  			else
		  				data.itemAt(row_dan).set('check',false);
	  			}
  			if(row_zhiguan_y!=null){
	  			if(basic_zhiguan_y==0)//基本医疗-直管建账全选,则要选中补充医疗-直管建账
	  				data.itemAt(row_zhiguan_y).set('check',true);
	  			else
	  				data.itemAt(row_zhiguan_y).set('check',false);
  			}
  			if(row_zhiguan_n!=null){
	  			if(basic_zhiguan_n==0)//基本医疗-直管不建账全选,则要选中补充医疗-直管不建账
	  				data.itemAt(row_zhiguan_n).set('check',true);
	  			else
	  				data.itemAt(row_zhiguan_n).set('check',false);
  			}
	  		}
	  		if(data.itemAt(row).get('aae140')=='21'){//如果操作的是补充医疗
	  			if(added_tong==1&&row_tong!=null){//选中补充医疗-统帐，则默认基本医疗-统帐全部选中
	  				for(var i=0;i<data.length;i++){
						if(data.itemAt(i).get('aae140')=='20'){
						if((data.itemAt(i).get('aaz289')>='2001'&&data.itemAt(i).get('aaz289')<='2005')&&data.itemAt(i).get('aaz289')!='2003')
								data.itemAt(i).set('check',true);
						}
	  				}
	  			}
	  			if(added_tong==0&&basic_tong==0&&row_tong!=null){//未选补充医疗-统帐，基本医疗-统帐全选,则默认基本医疗-统帐全部不选中
	  				for(var i=0;i<data.length;i++){
						if(data.itemAt(i).get('aae140')=='20'){
						if((data.itemAt(i).get('aaz289')>='2001'&&data.itemAt(i).get('aaz289')<='2005')&&data.itemAt(i).get('aaz289')!='2003')
								data.itemAt(i).set('check',false);
						}
	  				}
	  			}
	  			if(added_dan==1&&row_dan!=null)//选中补充医疗-单统，则默认基本医疗-单统全部选中
	  			{
	  				for(var i=0;i<data.length;i++){
						if(data.itemAt(i).get('aae140')=='20'){
							if((data.itemAt(i).get('aaz289')>='2006'&&data.itemAt(i).get('aaz289')<='2008')||data.itemAt(i).get('aaz289')=='2003')
								data.itemAt(i).set('check',true);
	  					}
	  				}
	  			}
	  			if(added_dan==0&&basic_dan==0&&row_dan!=null)//未补充医疗-单统，基本医疗-单统全选,则默认基本医疗-单统全部不选中
	  			{
	  				for(var i=0;i<data.length;i++){
						if(data.itemAt(i).get('aae140')=='20'){
							if((data.itemAt(i).get('aaz289')>='2006'&&data.itemAt(i).get('aaz289')<='2008')||data.itemAt(i).get('aaz289')=='2003')
	  							data.itemAt(i).set('check',false);
	  					}
	  				}
	  			}
	  			if(added_zhiguan_y==1&&row_zhiguan_y!=null)//选中补充医疗-直管建账，则默认基本医疗-直管建账全部选中
	  			{
	  				for(var i=0;i<data.length;i++){
						if(data.itemAt(i).get('aae140')=='20'){
							if(data.itemAt(i).get('aaz289')>='2009'&&data.itemAt(i).get('aaz289')<='2014'&&data.itemAt(i).get('aaz289')!='2011')
								data.itemAt(i).set('check',true);
	  					}
	  				}
	  			}
	  			if(added_zhiguan_y==0&&basic_zhiguan_y==0&&row_zhiguan_y!=null)//未补充医疗-直管建账，则默认基本医疗-直管建账全部不选中
	  			{
	  				for(var i=0;i<data.length;i++){
						if(data.itemAt(i).get('aae140')=='20'){
							if(data.itemAt(i).get('aaz289')>='2009'&&data.itemAt(i).get('aaz289')<='2014'&&data.itemAt(i).get('aaz289')!='2011')
	  							data.itemAt(i).set('check',false);
	  					}
	  				}
	  			}
	  			if(added_zhiguan_n==1&&row_zhiguan_n!=null)//选中补充医疗-直管不建账，则默认基本医疗-直管不建账全部选中
	  			{
	  				for(var i=0;i<data.length;i++){
						if(data.itemAt(i).get('aae140')=='20'){
							if(data.itemAt(i).get('aaz289')=='2015')
								data.itemAt(i).set('check',true);
	  					}
	  				}
	  			}
	  			if(added_zhiguan_n==0&&basic_zhiguan_n==0&&row_zhiguan_n!=null)//未补充医疗-直管不建账，则默认基本医疗-直管不建账全部不选中
	  			{
	  				for(var i=0;i<data.length;i++){
						if(data.itemAt(i).get('aae140')=='20'){
							if(data.itemAt(i).get('aaz289')=='2015')
	  							data.itemAt(i).set('check',false);
	  					}
	  				}
	  			}
	  		}
  		}
  	}
*/

