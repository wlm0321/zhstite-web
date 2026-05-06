/**
 * 人员参保关系变更模块
 * @author 周兆巍
 *
 */
 
 	//////////////////查找人员的险种信息/////////////////////
 	var aac001=null;
	function findPersonInsureInfo(response)
	{
    	aac001=response.aac001;
    	if(aac001!=""){ 
    		checkPersonIsRetireOrNot(aac001,checkPersonIsRetireOrNotSuccess,null,true,true);   	
    	    document.all.aac001.value=aac001;
    	    document.all.eac001.value=response.eac001;
    	    document.all.aac003.value=response.aac003;
    	}
	}	
    function findPersonInsureInfoFail(response){
        odin.showErrorMessage(response);
        odin.reset();
    }
    //////////////////校验人员是否是退休人员回调成功/////////////////////// 
    function checkPersonIsRetireOrNotSuccess(response){
    	if(response.data==true){
    		getEab001KeyAndValue(aac001,findEab001KeyAndValueSuccess,findPersonInsureInfoFail); 
    	}else{
    		alert("该人员已经待退休或者退休，不能做人员参保关系变更");
    		odin.reset();
    	}
    }   
    
    function findEab001KeyAndValueSuccess(response){

	   odin.reSetSelectData('eab001',response.data);     
	   odin.setSelectValue('eab001',response.data[0].value);
	   document.all.eab001_old.value=document.all.eab001_combo.value;
	   var aac001=document.all.aac001.value;
	   var eab001=response.data[0].value;   
	   if(aac001!=""&&eab001!=""){
    	  getPersonnelInsuranceInfoByAaz001(aac001,eab001,getPersonnelInsuranceInfoByAaz001Success,findPersonInsureInfoFail);
    	  document.all.eab001.value=eab001;
    	  if(response.data.length>1){
    	       document.all.flag.value="other";
    	       getPersonnelInsuranceInfoExceptAaz001(aac001,eab001,getPersonnelInsuranceInfoExceptAaz001Success,null);
    	  }
       }  
	}
	
    ///////////////////查找相应单位下委托的关系/////////////////////
	function getAae044(){
	  var aac001=document.all.aac001.value;
	  var eab001=document.all.eab001_combo.value;
	  var eab001_old=document.all.eab001_old.value;
	  searchText=eab001;
	  if(searchText!=""){
	      var response=checkTheInfoNumberIsOne(searchText,null,null);
		  var numFalg=response.orgIntelligentSearchPara.numFalg;
		  var doFalg=response.orgIntelligentSearchPara.doFalg;
	      if(numFalg==true){
		    	if(searchText!=""){
		    	  var rs=window.showModalDialog(contextPath+"/pages/organizationmgmt/common/OrgIntelligentSearch.jsp?searchText="+encodeURIComponent(encodeURIComponent(searchText))+"",null,"scroll:no;help:no;status:no;dialogWidth:34;dialogHeight:23");
				  document.all.aae044.value=rs.data.aae044;
				  document.all.eab001_combo.value=rs.data.eab001;
		          eab001=rs.data.eab001;
		    	} 	 		
	      }else{
	    		if(doFalg=='eab001'){
	    			var rs=getOrgInfoByEab001(searchText,null,null);
					document.all.aae044.value=rs.data.aae044;
					document.all.eab001_combo.value=rs.data.eab001;
			        eab001=rs.data.eab001;
	    		}
	    		if(doFalg=='aab030'){
	    			var rs=getOrgInfoByAab030(searchText,null,null); 
				    document.all.aae044.value=rs.data.aae044;
				    document.all.eab001_combo.value=rs.data.eab001;
		            eab001=rs.data.eab001;
	    		}
	    		if(doFalg=='aae044'){
	    			var rs=getOrgInfoByAae044(searchText,null,null);
					document.all.aae044.value=rs.data.aae044;
					document.all.eab001_combo.value=rs.data.eab001;
			        eab001=rs.data.eab001;	
	    		}
	      }	      
	  } 
	  if(aac001!=""&&eab001!=""){
    	    getPersonnelInsuranceInfoByAaz001(aac001,eab001,getPersonnelInsuranceInfoByAaz001Success,null);
    	    var flag=document.all.flag.value;
    	    if(flag=="other"){
    	       getPersonnelInsuranceInfoExceptAaz001(aac001,eab001,getPersonnelInsuranceInfoExceptAaz001Success,null);
    	    }
    	    if(eab001!=null&&eab001!=""&&eab001!=eab001_old){
    	       getPersonnelInsuranceInfoExceptAaz001(aac001,eab001,getPersonnelInsuranceInfoExceptAaz001Success,null);
    	       document.all.eab001_old.value=document.all.eab001_combo.value;
    	       document.all.eab001.value=document.all.eab001_combo.value;
    	    }
      }  
	}
	var aae180=0,flag=true;
	function getPersonnelInsuranceInfoByAaz001Success(response){
  		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(response.data.length);
  		var date = new Date(); 
  		
  		if(response.data[0]!=null&&response.data[0]!=""&&flag==true){
  			document.all.aae044.value=response.data[0].aae044;
//  			if(response.data[0].aae180==0){
//  				aae180=1340;
//  			}else{
//  			    aae180=response.data[0].aae180; 
//  			}
  			flag=false;
  		}else if(response.data[0]==null&&response.data[0]==""){
  			alert("输入的单位编码不存在！");
  		}		               	
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			if(response.data[i].check){
  			     ab02Data[i].data.check=true;
  			}
  			else{
  			     ab02Data[i].data.check=false;
  			}
  			if(response.data[i].aae030!=null&&response.data[i].aae030!=""){ 			     
                 if(response.data[i].aae030.length==6){
                 	ab02Data[i].data.aae030=response.data[i].aae030+"01";
                 }else{
                 	ab02Data[i].data.aae030=response.data[i].aae030;
                 }    
  			}else{
  				var aae035=document.all.aae035.value;
  				aae035=aae035.substr(0,4)+""+aae035.substr(5,2)+""+aae035.substr(8,2);
  				ab02Data[i].data.aae030=aae035;
  			}		
  			if(response.data[i].aae180!=""){
  			   ab02Data[i].data.aae180=response.data[i].aae180;
  			}else{
  			   if(response.data[i].aae140=="21"){
  			   	  ab02Data[i].data.aae180="0";
  			   }else{
  			      ab02Data[i].data.aae180=aae180;
  			   }
  			}
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;			         
  			ab02Data[i].data.aae044=response.data[i].aae044; 
  			ab02Data[i].data.eab001=response.data[i].eab001;
  			if(response.data[i].aac013==""){
  			    ab02Data[i].data.aac013="1";//原固定职工
  			}else{
  		    	ab02Data[i].data.aac013=response.data[i].aac013;
  			}
  			if(response.data[i].eac066==""){
  			    ab02Data[i].data.eac066="10";//参保身份是企业
  			}else{
  		    	ab02Data[i].data.eac066=response.data[i].eac066;
  			}
  			if(response.data[i].aab033==""){
  			    ab02Data[i].data.aab033="2";//税务征收（全部社保发放）
  			}else{
  		        ab02Data[i].data.aab033=response.data[i].aab033;
  			}
  			ab02Data[i].data.aaz157=response.data[i].aaz157;
  			ab02Data[i].data.aae200=response.data[i].aae200;					
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);	  
	}
	function getPersonnelInsuranceInfoExceptAaz001Success(response){
   		var ab02Store=Ext.getCmp("ab02_other").store;//创建grid这个对象
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aab033=response.data[i].aab033;		
  			ab02Data[i].data.aae140=response.data[i].aae140;
  			ab02Data[i].data.aaz289=response.data[i].aaz289;
  			ab02Data[i].data.aae030=response.data[i].aae030;
            ab02Data[i].data.aae180=response.data[i].aae180;
  			ab02Data[i].data.aae044=response.data[i].aae044;  						
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);   
    }
		
	////////////////////////根据组织ID过滤险种是否可以编辑////////////////////////
	function filterEdit(e){
        var eab001 = document.all.eab001.value;
        var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var eab001_grid = rowData.get('eab001');
        if(eab001!=eab001_grid&&column==7){  
           e.cancel=true;
        }
        else{
           e.cancel=false;
       }       
	}	
    ///////////////////////////////////////////     
    function renderDate(dateVal){
      if(!dateVal||dateVal==""){
       dateVal = new Date();
       }
       return odin.ext.util.Format.date(dateVal,'Y-m');
     }	

	/////////////数字判断函数IsNumeric()/////////////////
	function IsNumeric(oNum) 
	{ 
	  if(!oNum) return false; 
	  var strP= /^[0-9]+.?[0-9]*$/; 
	  if(!strP.test(oNum)) return false; 
	  try{ 
	  if(parseFloat(oNum)!=oNum) return false; 
	  } 
	  catch(ex) 
	  { 
	   return false; 
	  } 
	  return true; 
	}
		
    ///////////////////////过滤征缴费率////////////////////////
    function filterAae180(e){
        var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);      
        var aae180 = rowData.get('aae180');
        var data = odin.ext.getCmp('ab02').store.data;
        var sel_data;
		if (odin.cueSelectArrayData.length > 0) {
			eval("window." + field + "_select = odin.cueSelectArrayData; ");
		}
        if(eval("window."+field+"_select")){
            sel_data  = eval(field+"_select");
            for(i=0;i<sel_data.length;i++){
                if(sel_data[i][1] == value){
                    grid.store.getAt(row).set(field,sel_data[i][0]);
                }
            }
        }             
	    if(field == 'aae180'){
           if(IsNumeric(aae180)==false){
              odin.error('缴费基数必须是数字',showResult,'错误');
              getAae180(row);
           }
        }
	    grid.store.getAt(row).set("updateFlag","update");
    }	    
	showResult = function(btn){     
        
	}
    function getAae180(row){
	  var aac001=document.all.aac001.value;
	  var eab001=document.all.eab001_combo.value;
	  document.all.row.value=row;
	  if(aac001!=""&&eab001!=""){
    	    getPersonnelInsuranceInfoByAaz001(aac001,eab001,getAae180Success,null);
      }           
    }
    function getAae180Success(response){
       var row=document.all.row.value;
       var data=Ext.getCmp("ab02").store.data;
  	   data.itemAt(row).set('aae180',response.data[row].aae180);
    }
	///////////////////保存险种变更////////////////////////////
  	function save()
  	{ 
  	    var aae140_10=null;//企业养老
  	    var aae140_11=null;//机关养老
  	    var aae140_20=null;//基本医疗
        var aae140_21=null;//大病
        var aae140_22=null;//公务员补助
        var aae140_23=null;//城填职工补助	
        var aaz157_20=null;	
        var aaz157_21=null;	
        var aaz157_22=null;	
        var aaz157_23=null;	
   		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array(ab02Store.data.length);
  		for(var i=0;i<ab02Store.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			if(ab02Store.data.itemAt(i).get('check')==false&&ab02Store.data.itemAt(i).get('aae140')=="10"){
  			    aae140_10=null;
  			}else if(ab02Store.data.itemAt(i).get('check')!=false&&ab02Store.data.itemAt(i).get('aae140')=="10"){
  			    aae140_10=ab02Store.data.itemAt(i).get('aae140');		    
  			}
  			if(ab02Store.data.itemAt(i).get('check')==false&&ab02Store.data.itemAt(i).get('aae140')=="11"){
  			    aae140_11=null;
  			}else if(ab02Store.data.itemAt(i).get('check')!=false&&ab02Store.data.itemAt(i).get('aae140')=="11"){
  			    aae140_11=ab02Store.data.itemAt(i).get('aae140');		    
  			}  			
  			if(ab02Store.data.itemAt(i).get('check')==false&&ab02Store.data.itemAt(i).get('aae140')=="20"){
  			    aae140_20=null;
  			    aaz157_20=ab02Store.data.itemAt(i).get('aaz157');
  			}else if(ab02Store.data.itemAt(i).get('check')!=false&&ab02Store.data.itemAt(i).get('aae140')=="20"){
  			    aae140_20=ab02Store.data.itemAt(i).get('aae140');	
  			    aaz157_20=ab02Store.data.itemAt(i).get('aaz157');	    
  			}
  			if(ab02Store.data.itemAt(i).get('check')==false&&ab02Store.data.itemAt(i).get('aae140')=="21"){
  			    aae140_21=null;
  			    aaz157_21=ab02Store.data.itemAt(i).get('aaz157');
  			}else if(ab02Store.data.itemAt(i).get('check')!=false&&ab02Store.data.itemAt(i).get('aae140')=="21"){
  			    aae140_21=ab02Store.data.itemAt(i).get('aae140')
  			    aaz157_21=ab02Store.data.itemAt(i).get('aaz157');
  			}
  			if(ab02Store.data.itemAt(i).get('check')==false&&ab02Store.data.itemAt(i).get('aae140')=="22"){
  			    aae140_22=null;
  			    aaz157_22=ab02Store.data.itemAt(i).get('aaz157');
  			}else if(ab02Store.data.itemAt(i).get('check')!=false&&ab02Store.data.itemAt(i).get('aae140')=="22"){
  			    aae140_22=ab02Store.data.itemAt(i).get('aae140');
  			    aaz157_22=ab02Store.data.itemAt(i).get('aaz157');
  			}
  			if(ab02Store.data.itemAt(i).get('check')==false&&ab02Store.data.itemAt(i).get('aae140')=="23"){
  			    aae140_23=null;
  			    aaz157_23=ab02Store.data.itemAt(i).get('aaz157');
  			}else if(ab02Store.data.itemAt(i).get('check')!=false&&ab02Store.data.itemAt(i).get('aae140')=="23"){
  			    aae140_23=ab02Store.data.itemAt(i).get('aae140');
  			    aaz157_23=ab02Store.data.itemAt(i).get('aaz157');
  			}			 			
  		}
  		if(aae140_10!=null&&aae140_11!=null){
  			   alert("{企业养老}和{机关养老}不能同时参加!");
	           return;	
  		}
//  		if(aae140_20!=null&&aae140_10==null&&aae140_11==null){
//  			   alert("参加{基本医疗}必须同时参加机关养老或者企业养老!");
//	           return;	 			
//  		}
  		if(aae140_20==null&&(aaz157_20==null||aaz157_20=="")){//当基本医疗没参保的时候做增加
  	       if(aae140_21!=null){
	           alert("要参加{大病}必须先参保基本医疗保险!");
	           return;	
  		   } 
  	       if(aae140_22!=null){
	           alert("要参加{公务员补助}必须先参保基本医疗保险和大病!");
	           return;	
  		   } 
  		   if(aae140_23!=null){
	           alert("要参加{城填职工补助}必须先参保基本医疗保险和大病!");
	           return;	
  		   }   		   
	    }else if(aae140_20!=null&&(aaz157_20==null||aaz157_20=="")&&aae140_21==null){
		     alert("参保了基本医疗的同时必须同时参加大病!");
		     return;	 		    
	    }else if(aae140_20!=null&&(aaz157_20==null||aaz157_20=="")&&aae140_21!=null&&aae140_22!=null&&aae140_23!=null){
		     alert("{公务员补助}和{城填职工补助}不能同时参加,只能参加其中的一个!");
		     return; 	
		}else if(aae140_20==null&&(aaz157_20!=null||aaz157_20!="")&&aae140_21==null&&aae140_22!=null&&aae140_23!=null){
		     alert("{公务员补助}必须和基本医疗大病一起减少!");
		     return; 
		}else if(aae140_20==null&&(aaz157_20!=null||aaz157_20!="")&&aae140_21==null&&aae140_22!=null&&aae140_23==null){
		     alert("{城填职工补助}必须和基本医疗大病一起减少!");
		     return; 
		}else if(aae140_20==null&&(aaz157_20!=null||aaz157_20!="")&&aae140_21==null&&aae140_22==null&&aae140_23!=null){
		     alert("{公务员补助}和{城填职工补助}不能同时参加,只能参加其中的一个!");
		     return; 
		}else if((aaz157_20!=null||aaz157_20!="")&&aae140_20==null){//当基本医疗已经参保的时候做减少
  	       if(aae140_21!=null){
	           alert("{大病}必须和基本医疗保险同时减少!");
	           return;	
  		   } 			
	    }else if(aae140_20!=null&&(aaz157_20!=null||aaz157_20!="")&&aae140_21==null){
		     alert("要减少{大病}必须同时减少基本医疗!");
		     return;	 		    
	    }else if(aae140_20!=null&&(aaz157_20!=null||aaz157_20!="")&&aae140_21!=null&&aae140_22!=null&&aae140_23!=null){
		     alert("{公务员补助}和{城填职工补助}不能同时参加,只能参加其中的一个!");
		     return; 
		}
		odin.ext.getCmp('ab02').stopEditing(); 				 
      	odin.getGridJsonData("ab02");  
	    ab02Store=Ext.getCmp("ab02").store;
  		for(var i=0;i<ab02Store.data.length;i++){
  			var check=ab02Store.data.itemAt(i).get('check');
  			var aae140=ab02Store.data.itemAt(i).get('aae140');
	        if(check==true&&aae140=="22"){
    	    	document.all.assistanceflag.value="1";
    	    }	
  		}     	 	    
    	odin.submit(document.insureAlterForm_ins,saveSuccess,null);
    } 
    function saveSuccess(response)
    {
  		odin.alert('保存成功',doOther); 		
    }
    function doOther(btn)
    {
    	odin.reset();
        //getAae044();
    }
	
    //////////////////桌面清屏/////////////////
	function clear()
	{     
       	odin.formClear(document.insureAlterForm_ins);  	
       	var ab02Store=Ext.getCmp("ab02").store;
       	ab02Store.removeAll();
       	var ab02Store=Ext.getCmp("ab02_other").store;
       	ab02Store.removeAll();
       	intelligentSearch_clear();
	}
	
    ///////////////////////过滤征缴费率////////////////////////
    function filterAaz289(e){
        var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aae140 = rowData.get('aae140');
       
	    if(field == 'aaz289'){	       
           odin.loadDataForSelectStore('aaz289_filter','AAZ289',aae140,null);
        }        
    }

  	var ab02Data_old;
 	//////////////////过滤掉未选中的险种////////////////////////
	function filterAae140InGrid(){
		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array();
  		ab02Data_old=new Array();
		var i=0;
		var k=0;		   
 		while(i<ab02Store.data.length){  
	  			if(ab02Store.data.itemAt(i).get('check')){
	  		    	ab02Data[i]=new Ext.data.Record({});
		  			ab02Data[i].data.check=true;
		  			ab02Data[i].data.aae140=ab02Store.data.itemAt(i).get('aae140');
		  			ab02Data[i].data.aae180=ab02Store.data.itemAt(i).get('aae180');
		  			ab02Data[i].data.aab033=ab02Store.data.itemAt(i).get('aab033');
		  			ab02Data[i].data.aae030=ab02Store.data.itemAt(i).get('aae030');
		  			ab02Data[i].data.aaz289=ab02Store.data.itemAt(i).get('aaz289');
		  			ab02Data[i].data.eac066=ab02Store.data.itemAt(i).get('eac066');
		  			ab02Data[i].data.aae044=ab02Store.data.itemAt(i).get('aae044');
		  			ab02Data[i].data.aac013=ab02Store.data.itemAt(i).get('aac013');
		  			ab02Data[i].data.aaz157=ab02Store.data.itemAt(i).get('aaz157');
		  			ab02Data[i].data.eab001=ab02Store.data.itemAt(i).get('eab001');
		  			i++;		
  			    }else{
  			        ab02Data_old[k]=new Ext.data.Record({});
		  			ab02Data_old[k].data.check=false;
		  			ab02Data_old[k].data.aae140=ab02Store.data.itemAt(i).get('aae140');
		  			ab02Data_old[k].data.aae180=ab02Store.data.itemAt(i).get('aae180');
		  			ab02Data_old[k].data.aab033=ab02Store.data.itemAt(i).get('aab033');
		  			ab02Data_old[k].data.aae030=ab02Store.data.itemAt(i).get('aae030');
		  			ab02Data_old[k].data.aaz289=ab02Store.data.itemAt(i).get('aaz289');
		  			ab02Data_old[k].data.eac066=ab02Store.data.itemAt(i).get('eac066');
		  			ab02Data_old[k].data.aae044=ab02Store.data.itemAt(i).get('aae044');
		  			ab02Data_old[k].data.aac013=ab02Store.data.itemAt(i).get('aac013');
		  			ab02Data_old[k].data.aaz157=ab02Store.data.itemAt(i).get('aaz157');
		  			ab02Data_old[k].data.eab001=ab02Store.data.itemAt(i).get('eab001');			        
  			        ab02Store.remove(ab02Store.data.itemAt(i));
  			        k++;
  			    } 		       
 		  }   
 		  ab02Store.removeAll();
	  	  ab02Store.add(ab02Data); 
	}  
 	//////////////////取消过滤掉的险种////////////////////////
	function cancelAae140InGrid(){
		var ab02Store=Ext.getCmp("ab02").store;
  		var ab02Data=new Array();
  		var i=0
  		for(i;i<ab02Store.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aae140=ab02Store.data.itemAt(i).get('aae140');
  			ab02Data[i].data.aae180=ab02Store.data.itemAt(i).get('aae180');
  			ab02Data[i].data.aab033=ab02Store.data.itemAt(i).get('aab033');
  			ab02Data[i].data.aae030=ab02Store.data.itemAt(i).get('aae030');
  			ab02Data[i].data.aaz289=ab02Store.data.itemAt(i).get('aaz289');
  			ab02Data[i].data.eac066=ab02Store.data.itemAt(i).get('eac066');
  			ab02Data[i].data.aae044=ab02Store.data.itemAt(i).get('aae044');
  			ab02Data[i].data.aac013=ab02Store.data.itemAt(i).get('aac013');
  			ab02Data[i].data.aaz157=ab02Store.data.itemAt(i).get('aaz157');
  			ab02Data[i].data.eab001=ab02Store.data.itemAt(i).get('eab001');
  		} 
  		for(var j=i;j<ab02Data_old.length+i;j++){
  			ab02Data[j]=new Ext.data.Record({});
  			ab02Data[j].data.check=false;
  			ab02Data[j].data.aae140=ab02Data_old[j-i].data.aae140;
  			ab02Data[j].data.aae180=ab02Data_old[j-i].data.aae180;
  			ab02Data[j].data.aab033=ab02Data_old[j-i].data.aab033;
  			ab02Data[j].data.aaz289=ab02Data_old[j-i].data.aaz289;
  			ab02Data[j].data.eac066=ab02Data_old[j-i].data.eac066;
  			ab02Data[j].data.aae044=ab02Data_old[j-i].data.aae044;
  			ab02Data[j].data.aac013=ab02Data_old[j-i].data.aac013;
  			ab02Data[j].data.aaz157=ab02Data_old[j-i].data.aaz157;
  			ab02Data[j].data.eab001=ab02Data_old[j-i].data.eab001;
  		}  		  
 		ab02Store.removeAll();
	  	ab02Store.add(ab02Data); 
	} 	
	///////////////变动时间付初值//////////////////////
	function insertAae035(){
       var aae035=SysParam.sysdate;
       document.all.aae035.value=aae035.format('Y-m-d');
    }
    ///////////////////变动时间格式的控制///////////////////////
    function changeAae035(obj){
       var aae035=document.all.aae035.value;
       if(doChangeDate(obj,aae035)==false){
           document.all.aae035.value="";
       }
    }    
    //////////////对时间格式的控制///////////////////
    function doChangeDate(obj,time){
       var date=new Date();
       var year=date.getYear();
       var month=date.getMonth()+1;
       var day=date.getDate();
       if(month<10){
          month="0"+month;
       }
       if(day<10){
          day="0"+day;
       }
       if(time.length<8){
          alert("参保时间格式不对，手动输时正确的格式为『19841028』！");       
          return false;
       }
       if(obj.value.indexOf("-")>-1){
           time=time.substr(0,4)+""+time.substr(5,2)+""+time.substr(8,2);
       } 
       var dateValue=year+""+month+""+day; 
       if((time-dateValue>0)==true){
          alert("参保时间不能大于当前日期！");
          return false;
       }       
	   if(obj.value.indexOf("-")==-1){
			date = Date.parseDate(obj.value,'Ymd');
	   }else{
			date = Date.parseDate(obj.value,'Y-m-d');
	   }
	   obj.value = date.format('Y-m-d');
		
    }
    function changeAae200(){
		if(IsNumeric(document.all.aae200.value)==false)
		{
			alert("视同缴费月数必须是数字!");
			document.all.aae200.value="";
			return false;
		}  	
    }     	
	/////////////数字判断函数IsNumeric()/////////////////
	function IsNumeric(oNum) 
	{ 
	  if(!oNum) return false; 
	  var strP= /^[0-9]+.?[0-9]*$/; 
	  if(!strP.test(oNum)) return false; 
	  try{ 
	  if(parseFloat(oNum)!=oNum) return false; 
	  } 
	  catch(ex) 
	  { 
	   return false; 
	  } 
	  return true; 
	}	
	
	function query(){}
	function compute(){}
	
	function gridEdit(value, params, record, rowIndex, colIndex, ds){
		if(value == null || value == ""){
			
			return "<div style='background-color: rgb(180, 200, 220);'>请编辑</div>";
		}else{
			//return "<div style='background-color: rgb(0, 0, 0);'>"+value+"</div>";    			
			return value;
		}
	}	
	

